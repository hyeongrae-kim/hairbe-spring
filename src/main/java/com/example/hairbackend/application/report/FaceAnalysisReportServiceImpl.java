package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.face.entity.Enum.*;
import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.face.service.FaceProcessService;
import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.Enum.SentimentType;
import com.example.hairbackend.domain.hair.service.HairBookService;
import com.example.hairbackend.domain.report.dto.*;
import com.example.hairbackend.domain.report.entity.*;
import com.example.hairbackend.domain.report.entity.comparator.HairStyleScoreComparator;
import com.example.hairbackend.domain.report.entity.embeddable.RecommendedStyles;
import com.example.hairbackend.domain.report.entity.embeddable.SelectedStyles;
import com.example.hairbackend.domain.report.entity.embeddable.StylesToAvoid;
import com.example.hairbackend.domain.report.repository.*;
import com.example.hairbackend.domain.report.service.FaceAnalysisReportService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.text.Style;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FaceAnalysisReportServiceImpl implements FaceAnalysisReportService {
    private final FaceProcessService faceProcessService;
    private final UserRepository userRepository;
    private final FaceAnalysisRepository faceAnalysisRepository;
    private final FaceAnalysisReportRepository faceAnalysisReportRepository;
    private final ValidDescriptionOfEffectRepository validDescriptionOfEffectRepository;
    private final EffectOfStyleRepository effectOfStyleRepository;
    private final DescriptionOfEffectRepository descriptionOfEffectRepository;
    private final FaceShapeReportRepository faceShapeReportRepository;
    private final FaceRatioReportRepository faceRatioReportRepository;
    private final FaceFeatureReportRepository faceFeatureReportRepository;
    private final FaceTempleReportRepository faceTempleReportRepository;
    private final FacePhiltrumReportRepository facePhiltrumReportRepository;
    private final HairBookService hairBookService;

    /**
     * ==================================== create() ====================================
     * @param username
     * @param analysisFaceId
     * @return
     */
    @Override
    public FaceAnalysisReportDto create(String username, Long analysisFaceId) {
        User user = userRepository.findByName(username);
        FaceAnalysis faceAnalysis = faceAnalysisRepository.findById(analysisFaceId);

        // 1. FaceAnalysis 에서 불필요한 값 정제
        ProcessedFaceValue processedFaceValue = faceProcessService.processFaceValue(faceAnalysis);

        // 2. 사용자 얼굴 값 계산, 저장
        Long faceAnalysisReportId = createFaceAnalysisReport(user, processedFaceValue);

        // 3. FaceAnalysisReportDto 로 변환해서 반환
        return createFaceAnalysisReportDto(faceAnalysisReportId);
    }

    /**
     * @param username 사용자 이름
     * @return 특정 user 의 FaceAnalysisReport 들의 리스트를 최신순으로 정렬하여 반환함
     */
    @Override
    public List<FaceAnalysisReport> getLatestFaceAnalysisReport(String username){
        User user = userRepository.findByName(username);

        return faceAnalysisReportRepository.findByUserIdOrderByCreatedDateDesc(user.getId());
    }

    /**
     * =================== create () . createFaceAnalysisReport() =================
     * @param user 사용자
     * @param processedFaceValue 가공된 얼굴 분석 값
     * @return FaceAnalysisReport 를 생성, 생성된 FaceAnalysisReport 의 ID 를 반환
     */
    public Long createFaceAnalysisReport(User user, ProcessedFaceValue processedFaceValue){

        // 추천 / 비추천 헤어스타일 선별
        SelectedStyles selectedStyles = selectStyles(processedFaceValue);

        // 얼굴형 ~ 인중 결과보고서 알맞게 초기화
        FaceAnalysisReport faceAnalysisReport = FaceAnalysisReport.builder()
                .user(user)
                .faceShapeReport(faceShapeReportRepository.getFaceShapeReportByType(processedFaceValue.getFaceShapeType(), processedFaceValue.getFaceLengthType()))
                .faceRatioReport(faceRatioReportRepository.getFaceRatioReportByType(processedFaceValue.getFaceRatioType()))
                .faceFeatureReport(faceFeatureReportRepository.getFaceFeatureReportByType(processedFaceValue.getFaceFeatureType()))
                .faceTempleReport(faceTempleReportRepository.getFaceTempleReportByType(processedFaceValue.getFaceTempleType()))
                .facePhiltrumReport(facePhiltrumReportRepository.getFacePhiltrumReportByType(processedFaceValue.getFacePhiltrumType()))
                .selectedStyles(selectedStyles)
                .build();

        // 3. 추천 / 비추천 스타일에 대해 유효한 효과 / 효과 설명 (DescriptionOfEffect) -> ValidDescriptionEffect 에 저장
        saveValidDescriptionOfEffect(selectedStylesToHairStyleList(selectedStyles), processedFaceValue, faceAnalysisReport);

        // 이번 검사 id 값 반환
        return faceAnalysisReportRepository.save(faceAnalysisReport).getId();
    }

    /**
     * ======= create() . createFaceAnalysisReport() . selectStyles() =======
     * @param processedFaceValue
     * @return
     */
    private SelectedStyles selectStyles(ProcessedFaceValue processedFaceValue){
        List<EffectOfStyle> effects = effectOfStyleRepository.getAllEffectOfStyle();
        // 모든 헤어스타일 MAP 에 삽입, 점수는 1.0으로 초기화
        Map<HairStyle, Float> scoreProduct = initScoreMap();

        // 모든 효과에 대한 점수를 계산하며, 유효하다면 같은 헤어스타일에 대해 누적곱을 진행한다.
        for(EffectOfStyle effect : effects) {
            Float score = calculateEffectScore(processedFaceValue, effect);
            if (!(isValidEffect(effect, score)))
                continue;
            scoreProduct.replace(effect.getHairStyle(), scoreProduct.get(effect.getHairStyle()) * score);
        }
        // 같은 헤어스타일에 대한 점수 누적 곱이 끝났으니 Map -> List 변경
        List<HairStyleScore> scoreList = transferScoreMapToList(scoreProduct);

        RecommendedStyles recommendedStyles = recommendStyles(scoreList, processedFaceValue);
        StylesToAvoid stylesToAvoid = selectStylesToAvoid(scoreList, processedFaceValue);

        return SelectedStyles.builder()
                .recommendedStyles(recommendedStyles)
                .stylesToAvoid(stylesToAvoid)
                .build();
    }

    // 유효한 효과인지 확인
    private boolean isValidEffect(EffectOfStyle effect, Float effectScore){
        return (effect.getSentimentType().equals(SentimentType.NEGATIVE) && effectScore < 1.0)
                || (effect.getSentimentType().equals(SentimentType.POSITIVE) && effectScore > 1.0);
    }

    private Map<HairStyle, Float> initScoreMap(){
        Map<HairStyle, Float> scoreList = new HashMap<>();
        HairStyle[] allStyles = HairStyle.values();
        for(HairStyle hairStyle : allStyles){
            scoreList.put(hairStyle, 1.0F);
        }
        return scoreList;
    }

    private List<HairStyleScore> transferScoreMapToList(Map<HairStyle, Float> scoreProduct){
        List<HairStyleScore> hairStyleScores = new ArrayList<>();

        HairStyle[] allStyles = HairStyle.values();
        for(HairStyle hairStyle : allStyles){
            hairStyleScores.add(new HairStyleScore(hairStyle, scoreProduct.get(hairStyle)));
        }
        return hairStyleScores;
    }

    private RecommendedStyles recommendStyles(List<HairStyleScore> scores, ProcessedFaceValue processedFaceValue){
        HairStyle bestInLength = pickBestInCategory(Category.LENGTH, scores);
        HairStyle bestInBang = pickBestInCategory(Category.BANG, scores);
        HairStyle bestInLayered = pickBestInCategory(Category.LAYERED, scores);
        HairStyle bestInPerm = pickBestInCategory(Category.PERM, scores);
        return RecommendedStyles.builder()
                .recommendedLength(bestInLength)
                .lengthWasEffectedBy(writeEffectedBy(bestInLength, processedFaceValue))
                .recommendedLength(bestInBang)
                .lengthWasEffectedBy(writeEffectedBy(bestInBang, processedFaceValue))
                .recommendedLayered(bestInLayered)
                .layeredWasEffectedBy(writeEffectedBy(bestInLayered, processedFaceValue))
                .recommendedPerm(bestInPerm)
                .permWasEffectedBy(writeEffectedBy(bestInPerm, processedFaceValue))
                .build();
    }

    private HairStyle pickBestInCategory(Category category, List<HairStyleScore> scores){
        List<HairStyleScore> sameCategoryScores = scores.stream().filter(self->self.getHairStyle().getCategory().equals(category)).collect(Collectors.toList());
        sameCategoryScores.sort(new HairStyleScoreComparator().reversed());
        return sameCategoryScores.get(0).getHairStyle();
    }

    private StylesToAvoid selectStylesToAvoid(List<HairStyleScore> scores, ProcessedFaceValue processedFaceValue){
        HairStyle worstStyle = pickWorstInAll(0, scores);
        HairStyle secondWorstStyle = pickWorstInAll(1, scores);
        return StylesToAvoid.builder()
                .worstStyle(worstStyle)
                .worstWasEffectedBy(writeEffectedBy(worstStyle, processedFaceValue))
                .secondWorstStyle(secondWorstStyle)
                .secondWorstWasEffectedBy(writeEffectedBy(secondWorstStyle, processedFaceValue))
                .build();
    }

    private HairStyle pickWorstInAll(int worstIdx, List<HairStyleScore> scores){
        List<HairStyleScore> allScores = scores;
        allScores.sort(new HairStyleScoreComparator());
        return allScores.get(worstIdx).getHairStyle();
    }

    private String writeEffectedBy(HairStyle hairStyle, ProcessedFaceValue processedFaceValue){
        List<String> faceFeatureNames = new ArrayList<>();
        List<EffectOfStyle> effects = effectOfStyleRepository.getEffectsByHairStyle(hairStyle);
        for(EffectOfStyle effect : effects){
            Float effectScore = calculateEffectScore(processedFaceValue, effect);
            if(!isValidEffect(effect, effectScore))
                continue;
            faceFeatureNames.addAll(getValidFaceFeature(processedFaceValue, effect)) ;
        }
        // 중복된 얼굴 특징 제거
        Set<String> set = new HashSet<>(faceFeatureNames);
        StringBuilder ret = new StringBuilder();
        for(String s : set) {
            ret.append(s).append(", ");
        }
        ret.delete(ret.length() - 2, ret.length());
        return ret.toString();
    }

    private List<HairStyle> selectedStylesToHairStyleList(SelectedStyles selectedStyles){
        List<HairStyle> hairStyles = new ArrayList<>();
        hairStyles.add(selectedStyles.getRecommendedStyles().getRecommendedLength());
        hairStyles.add(selectedStyles.getRecommendedStyles().getRecommendedBang());
        hairStyles.add(selectedStyles.getRecommendedStyles().getRecommendedLayered());
        hairStyles.add(selectedStyles.getRecommendedStyles().getRecommendedPerm());
        hairStyles.add(selectedStyles.getStylesToAvoid().getWorstStyle());
        hairStyles.add(selectedStyles.getStylesToAvoid().getSecondWorstStyle());
        return hairStyles;
    }

    // 각 효과별 사용자의 얼굴 특징에 맞게 점수 계산
    private Float calculateEffectScore(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues){
        float result = 1.0F;

        // 얼굴형
        FaceShapeType fst = processedFaceValue.getFaceShapeType();
        if(fst.equals(FaceShapeType.ROUND)){
            result *= effectValues.getRoundFaceShape();
        }
        else if(fst.equals(FaceShapeType.OVAL)){
            result *= effectValues.getOvalFaceShape();
        }

        // 이목구비 크기
        FaceFeatureType fft = processedFaceValue.getFaceFeatureType();
        if(fft.equals(FaceFeatureType.LARGE_EYE)){
            result *= effectValues.getFeatureBig();
        }
        else if(fft.equals(FaceFeatureType.SMALL_EYE)){
            result *= effectValues.getFeatureSmall();
        }
        else if(fft.equals(FaceFeatureType.WELL_PROPORTIONED)){
            result *= effectValues.getFeatureNotSmall();
        }
        // 옆광대
        if(fst.getCheekbone()){
            result *= effectValues.getSideCheekBone();
        }
        // 옆광대
        JawShapeType jst = fst.getJawShape();
        if(jst.equals(JawShapeType.SQUARE) || jst.equals(JawShapeType.DIAMOND)){
            result *= effectValues.getSideJaw();
        }

        // 얼굴 가로 세로 비율
        FaceLengthType flt = processedFaceValue.getFaceLengthType();
        if(flt.equals(FaceLengthType.SHORT)){
            result *= effectValues.getShortFace();
        }
        else if(flt.equals(FaceLengthType.LONG)) {
            result *= effectValues.getLongFace();
        }

        // 상 중 하안부
        FaceRatioType frt = processedFaceValue.getFaceRatioType();
        if(frt.equals(FaceRatioType.LONG_UPPER)){
            result *= effectValues.getLongUpperFace();
        }
        else if(frt.equals(FaceRatioType.LONG_MIDDLE)){
            result *= effectValues.getLongMidFace();
        }
        else if(frt.equals(FaceRatioType.LONG_LOWER)){
            result *= effectValues.getLongLowerFace();
        }
        else if(frt.equals(FaceRatioType.SHORT_UPPER)){
            result *= effectValues.getShortUpperFace();
        }
        else if(frt.equals(FaceRatioType.SHORT_MIDDLE)){
            result *= effectValues.getShortMidFace();
        }
        else if(frt.equals(FaceRatioType.SHORT_LOWER)){
            result *= effectValues.getShortLowerFace();
        }

        // 인중 긴지
        if(processedFaceValue.getFacePhiltrumType().equals(FacePhiltrumType.LONG)){
            result *= effectValues.getIsPhiltrumLong();
        }
        // 관자놀이 여백 있는지
        if(processedFaceValue.getFaceTempleType().equals(FaceTempleType.WIDE)){
            result *= effectValues.getIsTempleWide();
        }
        return result;
    }

    // ('짧은 얼굴', '옆 턱'가 영향을 미쳤어요) - 어떠한 얼굴 특징으로 인해 헤어가 추천되었는지 요소들을 String List 로 반환해주는 함수
    private List<String> getValidFaceFeature(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues){
        List<String> ret = new ArrayList<>();

        // 얼굴형
        FaceShapeType fst = processedFaceValue.getFaceShapeType();
        if(fst.equals(FaceShapeType.ROUND) && effectValues.getRoundFaceShape() != 1.0){
            ret.add("'둥근형 얼굴'");
        }
        else if(fst.equals(FaceShapeType.OVAL) && effectValues.getOvalFaceShape() != 1.0){
            ret.add("'계란형 얼굴'");
        }

        // 이목구비 크기
        FaceFeatureType fft = processedFaceValue.getFaceFeatureType();
        if(fft.equals(FaceFeatureType.LARGE_EYE) && effectValues.getFeatureBig() != 1.0){
            ret.add("'큰 눈'");
        }
        else if(fft.equals(FaceFeatureType.SMALL_EYE)){
            ret.add("'수수한 눈'");
        }
        else if(fft.equals(FaceFeatureType.WELL_PROPORTIONED)){
            ret.add("'적절한 크기의 눈'");
        }
        // 옆광대
        if(fst.getCheekbone()){
            ret.add("'옆 광대'");
        }
        // 옆광대
        JawShapeType jst = fst.getJawShape();
        if(jst.equals(JawShapeType.SQUARE) || jst.equals(JawShapeType.DIAMOND)){
            ret.add("'옆 턱'");
        }

        // 얼굴 가로 세로 비율
        FaceLengthType flt = processedFaceValue.getFaceLengthType();
        if(flt.equals(FaceLengthType.SHORT)){
            ret.add("'짧은 얼굴'");
        }
        else if(flt.equals(FaceLengthType.LONG)) {
            ret.add("'긴 얼굴'");
        }

        // 상 중 하안부
        FaceRatioType frt = processedFaceValue.getFaceRatioType();
        if(frt.equals(FaceRatioType.LONG_UPPER)){
            ret.add("'긴 상안부'");
        }
        else if(frt.equals(FaceRatioType.LONG_MIDDLE)){
            ret.add("'긴 중안부'");
        }
        else if(frt.equals(FaceRatioType.LONG_LOWER)){
            ret.add("'긴 하안부'");
        }
        else if(frt.equals(FaceRatioType.SHORT_UPPER)){
            ret.add("'짧은 상안부'");
        }
        else if(frt.equals(FaceRatioType.SHORT_MIDDLE)){
            ret.add("'짧은 중안부'");
        }
        else if(frt.equals(FaceRatioType.SHORT_LOWER)){
            ret.add("'짧은 하안부'");
        }

        // 인중 긴지
        if(processedFaceValue.getFacePhiltrumType().equals(FacePhiltrumType.LONG)){
            ret.add("'긴 인중'");
        }
        // 관자놀이 여백 있는지
        if(processedFaceValue.getFaceTempleType().equals(FaceTempleType.WIDE)){
            ret.add("'관자놀이 쪽 여백'");
        }
        return ret;
    }

    /**
     * ======= creat() . createFaceAnalysisReport() . saveValidDescriptionOfEffect() =======
     * 선별된 헤어스타일들의 효과들 중, 사용자에게 유효한 값을 선별하여 validDescriptionOfEffect 를 생성, 저장한다.
     * @param hairStyles 선별된 헤어스타일 리스트
     * @param processedFaceValue
     * @param faceAnalysisReport
     */

    private void saveValidDescriptionOfEffect(List<HairStyle> hairStyles, ProcessedFaceValue processedFaceValue, FaceAnalysisReport faceAnalysisReport){
        for(HairStyle hairStyle : hairStyles){
            List<EffectOfStyle> effects = effectOfStyleRepository.getEffectsByHairStyle(hairStyle);
            for(EffectOfStyle effect : effects){
                Float effectScore = calculateEffectScore(processedFaceValue, effect);
                if(!isValidEffect(effect, effectScore))
                    continue;
                validDescriptionOfEffectRepository.save(ValidDescriptionOfEffect.builder()
                       .descriptionOfEffect(descriptionOfEffectRepository.getDescriptionOfEffect(effect.getDescriptionOfEffect().getId()))
                       .faceAnalysisReport(faceAnalysisReport)
                       .build());
            }
        }
    }


    // 추후 특정 헤어가 선택된 경우에 대해서만 유효한 효과를 확인하는 로직 적용되면 들어갈 예정
//    private boolean isValidEffectOnSpecificHairStyle(EffectOfStyle effect, HairStyle hairStyle){
//        if(effect.getValidOnSpecificLength() == null)
//            return true;
//        return hairStyle.equals(effect.getValidOnSpecificLength());
//    }

    /**
     * =============== create() . createFaceAnalysisReportDto() =============
     * FaceAnalysisReportDto 반환
     * @param faceAnalysisReportId
     * @return
     */
    @Override
    public FaceAnalysisReportDto createFaceAnalysisReportDto(Long faceAnalysisReportId){
        FaceAnalysisReport faceAnalysisReport = faceAnalysisReportRepository.findById(faceAnalysisReportId);

        return FaceAnalysisReportDto.builder()
                .faceShapeReportDto(faceAnalysisReport.getFaceShapeReport())
                .faceRatioReportDto(faceAnalysisReport.getFaceRatioReport())
                .faceFeatureReportDto(faceAnalysisReport.getFaceFeatureReport())
                .facePhiltrumReportDto(faceAnalysisReport.getFacePhiltrumReport())
                .faceTempleReportDto(faceAnalysisReport.getFaceTempleReport())
                .recommendedStylesDto(writeRecommendedStyle(faceAnalysisReport))
                .stylesToAvoidDto(writeStylesToAvoid(faceAnalysisReport))
                .build();
    }

    /**
     * FaceAnalysisReportDto . RecommendedStyles 을 반환
     */
    private RecommendedStylesDto writeRecommendedStyle(FaceAnalysisReport faceAnalysisReport){

        return RecommendedStylesDto.builder()
                .length(writeRecommendedStyleAndReason(faceAnalysisReport, Category.LENGTH))
                .bang(writeRecommendedStyleAndReason(faceAnalysisReport, Category.BANG))
                .layered(writeRecommendedStyleAndReason(faceAnalysisReport, Category.LAYERED))
                .perm(writeRecommendedStyleAndReason(faceAnalysisReport, Category.PERM))
                .build();
    }

    /**
     * FaceAnalysisReportDto . StylesToAvoid 를 반환
     */
    private StylesToAvoidDto writeStylesToAvoid(FaceAnalysisReport faceAnalysisReport){

        return StylesToAvoidDto.builder()
                .worst(writeAvoidedStyleAndReason(faceAnalysisReport, 1))
                .secondWorst(writeAvoidedStyleAndReason(faceAnalysisReport, 2))
                .build();
    }

    /**
     * FaceAnalysisReportDto . RecommendedStyles . SelectedStyleAndReason 을 반환
     */
    private SelectedStyleAndReason writeRecommendedStyleAndReason(FaceAnalysisReport faceAnalysisReport, Category category){
        SelectedReason selectedReason = writeSelectedReason(faceAnalysisReport, getRecommendedHair(faceAnalysisReport, category), true);

        return SelectedStyleAndReason.builder()
                .hairStyleCode(getRecommendedHair(faceAnalysisReport, category)) // getRecommendedHair
                .styleName(getRecommendedHair(faceAnalysisReport, category).getName())
                .effectedBy(writeEffectedBy(getRecommendedEffectedBy(faceAnalysisReport, category)))
                .imgUrl(getSingleImgUrl(selectedReason.getImgUrls()))
                .selectedReason(selectedReason)
                .build();
    }

    /**
     * FaceAnalysisReportDto . StylesToAvoid . SelectedStyleAndReason 을 반환
     */
    private SelectedStyleAndReason writeAvoidedStyleAndReason(FaceAnalysisReport faceAnalysisReport, int worstRank){
        SelectedReason selectedReason = writeSelectedReason(faceAnalysisReport, getWorstHair(faceAnalysisReport, worstRank), false);

        return SelectedStyleAndReason.builder()
                .hairStyleCode(getWorstHair(faceAnalysisReport, worstRank)) // getRecommendedHair
                .styleName(getWorstHair(faceAnalysisReport, worstRank).getName())
                .effectedBy(writeEffectedBy(getWorstEffectedBy(faceAnalysisReport, worstRank)))
                .imgUrl(getSingleImgUrl(selectedReason.getImgUrls()))
                .selectedReason(selectedReason)
                .build();
    }

    private HairStyle getRecommendedHair(FaceAnalysisReport faceAnalysisReport, Category category){
        RecommendedStyles recommendedStyles = faceAnalysisReport.getSelectedStyles().getRecommendedStyles();

        if(category.equals(Category.LENGTH)){
            return recommendedStyles.getRecommendedLength();
        }
        else if(category.equals(Category.BANG)){
            return recommendedStyles.getRecommendedBang();
        }
        else if(category.equals(Category.LAYERED)){
            return recommendedStyles.getRecommendedLayered();
        }
        return recommendedStyles.getRecommendedPerm();
    }


    private String getRecommendedEffectedBy(FaceAnalysisReport faceAnalysisReport, Category category){
        RecommendedStyles recommendedStyles = faceAnalysisReport.getSelectedStyles().getRecommendedStyles();

        if(category.equals(Category.LENGTH)){
            return recommendedStyles.getLengthWasEffectedBy();
        }
        else if(category.equals(Category.BANG)){
            return recommendedStyles.getBangWasEffectedBy();
        }
        else if(category.equals(Category.LAYERED)){
            return recommendedStyles.getLayeredWasEffectedBy();
        }
        return recommendedStyles.getPermWasEffectedBy();
    }

    private HairStyle getWorstHair(FaceAnalysisReport faceAnalysisReport, int worstRank){
        StylesToAvoid stylesToAvoid = faceAnalysisReport.getSelectedStyles().getStylesToAvoid();

        if(worstRank == 1){
            return stylesToAvoid.getWorstStyle();
        }
        return stylesToAvoid.getSecondWorstStyle();
    }

    private String getWorstEffectedBy(FaceAnalysisReport faceAnalysisReport, int worstRank){
        StylesToAvoid stylesToAvoid = faceAnalysisReport.getSelectedStyles().getStylesToAvoid();
         if(worstRank == 1){
            return stylesToAvoid.getWorstWasEffectedBy();
        }
        return stylesToAvoid.getSecondWorstWasEffectedBy();
    }

    private String writeEffectedBy(String effectedBy){
        return effectedBy + "(이)가 영향을 미쳤어요.";
    }

    private String getSingleImgUrl(List<String> imgUrls){
        if(imgUrls.isEmpty())
            return null;
        return imgUrls.get(0);
    }

    /**
     * FaceAnalysisReportDto . RecommendedStyles / StylesToAvoid . SelectedStyleAndReason . SelectedReason 을 반환
     */
    private SelectedReason writeSelectedReason(FaceAnalysisReport faceAnalysisReport, HairStyle hairStyle, Boolean isRecommended){
        List<ValidDescriptionOfEffect> validDescriptionOfEffectList = faceAnalysisReport.getValidDescriptionOfEffects().stream()
                .filter(self->self.getDescriptionOfEffect().getEffectOfStyle().getHairStyle().equals(hairStyle))
                .collect(Collectors.toList());

        SelectedReasonBody reason = SelectedReasonBody.builder()
                .title(getReasonTitle(hairStyle, isRecommended)).build();

        SelectedReasonBody preferredStyling = SelectedReasonBody.builder()
                .title(getPreferredStylingTitle(hairStyle, isRecommended)).build();

        for (ValidDescriptionOfEffect validEffect : validDescriptionOfEffectList){
            SentimentType sentimentType = validEffect.getDescriptionOfEffect().getEffectOfStyle().getSentimentType();
            // 1. 추천 && 긍정
            if(isRecommended && sentimentType.equals(SentimentType.POSITIVE)){
                reason.getSummery().add(validEffect.getDescriptionOfEffect().getSubMessageForRecommended());
                reason.getParagraphs().add(validEffect.getDescriptionOfEffect().getMessageForRecommended());
            }
            // 2. 추천 && 부정
            else if(isRecommended){
                preferredStyling.getSummery().add(validEffect.getDescriptionOfEffect().getSubMessageForRecommended());
                preferredStyling.getParagraphs().add(validEffect.getDescriptionOfEffect().getMessageForRecommended());
            }
            // 3. 비추 && 긍정
            else if(sentimentType.equals(SentimentType.POSITIVE)){
                preferredStyling.getSummery().add(validEffect.getDescriptionOfEffect().getSubMessageForToAvoid());
                preferredStyling.getParagraphs().add(validEffect.getDescriptionOfEffect().getMessageForToAvoid());
            }
            // 4. 비추 && 부정
            else {
                reason.getSummery().add(validEffect.getDescriptionOfEffect().getSubMessageForToAvoid());
                reason.getParagraphs().add(validEffect.getDescriptionOfEffect().getMessageForToAvoid());
            }
        }

        return SelectedReason.builder()
                .reason(reason)
                .preferredStyling(preferredStyling)
                .writtenAbout(writeWrittenAbout(getFaceAnalysisReportEffectedBy(faceAnalysisReport, hairStyle)))
                .imgUrls(hairBookService.getHairImgUrlListByHairStyle(hairStyle))
                .build();
    }

    private String getFaceAnalysisReportEffectedBy(FaceAnalysisReport faceAnalysisReport, HairStyle hairStyle){
        RecommendedStyles recommendedStyles = faceAnalysisReport.getSelectedStyles().getRecommendedStyles();
        StylesToAvoid stylesToAvoid = faceAnalysisReport.getSelectedStyles().getStylesToAvoid();
        if(hairStyle.equals(recommendedStyles.getRecommendedLength())) {
            return recommendedStyles.getLengthWasEffectedBy();
        }
        else if(hairStyle.equals(recommendedStyles.getRecommendedBang())) {
            return recommendedStyles.getBangWasEffectedBy();
        }
        else if(hairStyle.equals(recommendedStyles.getRecommendedLayered())) {
            return recommendedStyles.getLayeredWasEffectedBy();
        }
        else if(hairStyle.equals(recommendedStyles.getRecommendedPerm())) {
            return recommendedStyles.getPermWasEffectedBy();
        }
        else if(hairStyle.equals(stylesToAvoid.getWorstStyle())){
            return stylesToAvoid.getWorstWasEffectedBy();
        }
        return stylesToAvoid.getSecondWorstWasEffectedBy();
    }

    private String writeWrittenAbout(String effectedBy){
        return "다양한 추천 이유 중, " + effectedBy + "의 특징을 반영해서 작성하였어요.";
    }

    private String getReasonTitle(HairStyle hairStyle, Boolean isRecommended){
        if (isRecommended)
            return "헤어비가 " + hairStyle.getName() + "을(를) 추천드리는 이유";
        return "헤어비가 " + hairStyle.getName() + "을(를) 비추하는 이유";
    }

    private String getPreferredStylingTitle(HairStyle hairStyle, Boolean isRecommended){
        if (isRecommended)
            return "이렇게 하면 " + hairStyle.getName() + " 더 어울릴 수 있어요";
        return hairStyle.getName() + " 대신 할 수 있는 스타일";
    }



}
