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
import com.example.hairbackend.domain.report.repository.*;
import com.example.hairbackend.domain.report.service.FaceAnalysisReportService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
     * 사용자 이름 받아 사용자의 과거 검사 기록(UserFaceAnalysisResults)의 값을 리스트로 반환
     * @param username
     * @return
     */
    @Override
    public List<FaceAnalysisReport> getLatestFaceAnalysisReport(String username){
        User user = userRepository.findByName(username);
        // 사용자의 모든 과거 검사 결과값을 최신순으로 정렬해서 반환

        return faceAnalysisReportRepository.findByUserIdOrderByCreatedDateDesc(user.getId());
    }

    // 사용자 얼굴형 검사 결과 생성, 저장 후 id 반환
    public Long createFaceAnalysisReport(User user, ProcessedFaceValue processedFaceValue){

        // 1. 얼굴형 검사 결과보고서 생성 / 1 ~ 5번은 바로 생성)
        FaceAnalysisReport faceAnalysisReport = FaceAnalysisReport.builder()
                .user(user)
                .faceShapeReport(faceShapeReportRepository.getFaceShapeReportByType(processedFaceValue.getFaceShapeType(), processedFaceValue.getFaceLengthType()))
                .faceRatioReport(faceRatioReportRepository.getFaceRatioReportByType(processedFaceValue.getFaceRatioType()))
                .faceFeatureReport(faceFeatureReportRepository.getFaceFeatureReportByType(processedFaceValue.getFaceFeatureType()))
                .faceTempleReport(faceTempleReportRepository.getFaceTempleReportByType(processedFaceValue.getFaceTempleType()))
                .facePhiltrumReport(facePhiltrumReportRepository.getFacePhiltrumReportByType(processedFaceValue.getFacePhiltrumType()))
                .build();

        // 2. 추천 / 비추천 스타일 선정
        SelectedStyles selectedStyles = selectStyles(processedFaceValue, faceAnalysisReport);

        // 3. 추천 / 비추천 스타일에 대해 유효한 효과와 그 효과에 대한 설명 -> 유효한 효과 설명으로 저장
        saveValidDescriptionOfEffect(selectedStyles.getRecommended(), true, processedFaceValue, faceAnalysisReport);
        saveValidDescriptionOfEffect(selectedStyles.getWorst(), false, processedFaceValue, faceAnalysisReport);

        // 이번 검사 id 값 반환
        return faceAnalysisReportRepository.save(faceAnalysisReport).getId();
    }

    private SelectedStyles selectStyles(ProcessedFaceValue processedFaceValue, FaceAnalysisReport faceAnalysisReport){
        List<EffectOfStyle> effects = effectOfStyleRepository.getAllEffectOfStyle();
        List<HairStyleScore> styleScores = createAllHairScoreList();
        for(EffectOfStyle effect : effects){
            Float score = calculateEffectScore(processedFaceValue, effect);
            if (!(isValidEffect(effect, score)))
                continue;
            for(HairStyleScore styleScore : styleScores) {
                if (!effect.getHairStyle().equals(styleScore.getHairStyle()))
                    continue;
                styleScore.setScore(styleScore.getScore() * score);
                break;
            }
        }
        List<HairStyle> recommended = new ArrayList<>();
        recommended.add(styleScores.stream().filter(self->self.getHairStyle().getCategory().equals(Category.LENGTH)).sorted(Comparator.comparing(HairStyleScore::getScore)).collect(Collectors.toList()).get(0).getHairStyle());
        faceAnalysisReport.setRecommendedLength(recommended.get(0));
        faceAnalysisReport.setLengthWasEffectedBy(writeEffectedBy(recommended.get(0), processedFaceValue));

        recommended.add(styleScores.stream().filter(self->self.getHairStyle().getCategory().equals(Category.BANG)).sorted(Comparator.comparing(HairStyleScore::getScore)).collect(Collectors.toList()).get(0).getHairStyle());
        faceAnalysisReport.setRecommendedBang(recommended.get(1));
        faceAnalysisReport.setBangWasEffectedBy(writeEffectedBy(recommended.get(1), processedFaceValue));

        recommended.add(styleScores.stream().filter(self->self.getHairStyle().getCategory().equals(Category.LAYERED)).sorted(Comparator.comparing(HairStyleScore::getScore)).collect(Collectors.toList()).get(0).getHairStyle());
        faceAnalysisReport.setRecommendedLayered(recommended.get(2));
        faceAnalysisReport.setLayeredWasEffectedBy(writeEffectedBy(recommended.get(2), processedFaceValue));

        recommended.add(styleScores.stream().filter(self->self.getHairStyle().getCategory().equals(Category.PERM)).sorted(Comparator.comparing(HairStyleScore::getScore)).collect(Collectors.toList()).get(0).getHairStyle());
        faceAnalysisReport.setRecommendedPerm(recommended.get(3));
        faceAnalysisReport.setPermWasEffectedBy(writeEffectedBy(recommended.get(3), processedFaceValue));

        List<HairStyleScore> worstTemp = styleScores.stream().sorted(Comparator.comparing(HairStyleScore::getScore).reversed()).collect(Collectors.toList()).subList(0,2);
        List<HairStyle> worst = worstTemp.stream().map(HairStyleScore::getHairStyle).collect(Collectors.toList());

        return new SelectedStyles(recommended, worst);
    }

    private List<HairStyleScore> createAllHairScoreList(){
        List<HairStyleScore> styleScores = new ArrayList<>();
        HairStyle[] allStyles = HairStyle.values();
        for(HairStyle hairStyle : allStyles){
            styleScores.add(new HairStyleScore(hairStyle, 1.0F));
        }
        return styleScores;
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
        Set<String> set = new HashSet<>(faceFeatureNames);
        StringBuilder ret = new StringBuilder();
        for(String s : set) {
            ret.append(s).append(", ");
        }
        ret.delete(ret.length() - 2, ret.length() - 1);
        return ret.toString();
    }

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


    private void saveValidDescriptionOfEffect(List<HairStyle> hairStyles, Boolean isRecommended, ProcessedFaceValue processedFaceValue, FaceAnalysisReport faceAnalysisReport){
        for(HairStyle hairStyle : hairStyles){
            List<EffectOfStyle> effects = effectOfStyleRepository.getEffectsByHairStyle(hairStyle);
            for(EffectOfStyle effect : effects){
                Float effectScore = calculateEffectScore(processedFaceValue, effect);
                if(isValidEffect(effect, effectScore)){
                    validDescriptionOfEffectRepository.save(ValidDescriptionOfEffect.builder()
                           .descriptionOfEffect(descriptionOfEffectRepository.getDescriptionOfEffectByEffectIdAndIsRecommended(effect, isRecommended))
                           .faceAnalysisReport(faceAnalysisReport)
                           .build());
                }
            }
        }
    }

    // 유효한 효과인지 확인
    private boolean isValidEffect(EffectOfStyle effect, Float effectScore){
        return (effect.getSentimentType().equals(SentimentType.NEGATIVE) && effectScore < 1.0)
                || (effect.getSentimentType().equals(SentimentType.POSITIVE) && effectScore > 1.0);
    }

    private boolean isValidEffectOnSpecificHairStyle(EffectOfStyle effect, HairStyle hairStyle){
        if(effect.getValidOnSpecificLength() == null)
            return true;
        return hairStyle.equals(effect.getValidOnSpecificLength());
    }

    // 각 효과별 한줄계산
    private Float calculateEffectScore(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues){
        Float result = 1.0F;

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

    // 여기서부터는 구분되어야하는 함수
    // 이미 만들어진 결과보고서의 id로 DTO 만들어서 반환함.
    @Override
    public FaceAnalysisReportDto createFaceAnalysisReportDto(Long faceAnalysisReportId){
        FaceAnalysisReport faceAnalysisReport = faceAnalysisReportRepository.findById(faceAnalysisReportId);

        return FaceAnalysisReportDto.builder()
                .faceShapeReport(faceAnalysisReport.getFaceShapeReport())
                .faceRatioReport(faceAnalysisReport.getFaceRatioReport())
                .faceFeatureReport(faceAnalysisReport.getFaceFeatureReport())
                .facePhiltrumReport(faceAnalysisReport.getFacePhiltrumReport())
                .faceTempleReport(faceAnalysisReport.getFaceTempleReport())
                .recommendedStyles(writeRecommendedStyle(faceAnalysisReport))
                .stylesToAvoid(writeStylesToAvoid(faceAnalysisReport))
                .build();
    }

    private RecommendedStyles writeRecommendedStyle(FaceAnalysisReport faceAnalysisReport){

        return RecommendedStyles.builder()
                .length(writeRecommendedStyleAndReason(faceAnalysisReport, Category.LENGTH))
                .bang(writeRecommendedStyleAndReason(faceAnalysisReport, Category.BANG))
                .layered(writeRecommendedStyleAndReason(faceAnalysisReport, Category.LAYERED))
                .perm(writeRecommendedStyleAndReason(faceAnalysisReport, Category.PERM))
                .build();
    }


    private StylesToAvoid writeStylesToAvoid(FaceAnalysisReport faceAnalysisReport){

        return StylesToAvoid.builder()
                .worst(writeAvoidedStyleAndReason(faceAnalysisReport, 1))
                .secondWorst(writeAvoidedStyleAndReason(faceAnalysisReport, 2))
                .build();
    }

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

    private HairStyle getWorstHair(FaceAnalysisReport faceAnalysisReport, int worstRank){
        if(worstRank == 1){
            return faceAnalysisReport.getWorstStyle();
        }
        return faceAnalysisReport.getSecondWorstStyle();
    }

    private String getWorstEffectedBy(FaceAnalysisReport faceAnalysisReport, int worstRank){
         if(worstRank == 1){
            return faceAnalysisReport.getWorstWasEffectedBy();
        }
        return faceAnalysisReport.getSecondWorstWasEffectedBy();
    }
    private HairStyle getRecommendedHair(FaceAnalysisReport faceAnalysisReport, Category category){
        if(category.equals(Category.LENGTH)){
            return faceAnalysisReport.getRecommendedLength();
        }
        else if(category.equals(Category.BANG)){
            return faceAnalysisReport.getRecommendedBang();
        }
        else if(category.equals(Category.LAYERED)){
            return faceAnalysisReport.getRecommendedLayered();
        }
        return faceAnalysisReport.getRecommendedPerm();
    }
    private String getRecommendedEffectedBy(FaceAnalysisReport faceAnalysisReport, Category category){
        if(category.equals(Category.LENGTH)){
            return faceAnalysisReport.getLengthWasEffectedBy();
        }
        else if(category.equals(Category.BANG)){
            return faceAnalysisReport.getBangWasEffectedBy();
        }
        else if(category.equals(Category.LAYERED)){
            return faceAnalysisReport.getLayeredWasEffectedBy();
        }
        return faceAnalysisReport.getPermWasEffectedBy();
    }

    private String writeEffectedBy(String effectedBy){
        return effectedBy + "(이)가 영향을 미쳤어요.";
    }

    private String writeWrittenAbout(String effectedBy){
        return "다양한 추천 이유 중, " + effectedBy + "의 특징을 반영해서 작성하였어요.";
    }

    private String getSingleImgUrl(List<String> imgUrls){
        if(imgUrls.isEmpty())
            return null;
        return imgUrls.get(0);
    }

    private SelectedReason writeSelectedReason(FaceAnalysisReport faceAnalysisReport, HairStyle hairStyle, Boolean isRecommended){
        List<ValidDescriptionOfEffect> descriptionOfEffects = validDescriptionOfEffectRepository.findByFaceAnalysisReportIdAndHairStyle(faceAnalysisReport.getId(), hairStyle);

        SelectedReasonBody reason = SelectedReasonBody.builder()
                .title(getReasonTitle(hairStyle, isRecommended)).build();

        SelectedReasonBody preferredStyling = SelectedReasonBody.builder()
                .title(getPreferredStylingTitle(hairStyle, isRecommended)).build();

        for (ValidDescriptionOfEffect vEffect : descriptionOfEffects){
            SentimentType sentimentType = vEffect.getDescriptionOfEffect().getEffectOfStyle().getSentimentType();
            // 1. 긍정인 경우
            if(isDescriptionForReason(sentimentType, isRecommended)){
                // List 도 외부에서 값을 추가하는 건 피해야하는 행위인가?
                reason.getSummery().add(vEffect.getDescriptionOfEffect().getSubMessage()); // 추천하는 이유 한줄요약
                reason.getParagraphs().add(vEffect.getDescriptionOfEffect().getMessage()); // 추천하는 이유 설명
            }
            // 2. 부정인 경우
            else {
                preferredStyling.getSummery().add(vEffect.getDescriptionOfEffect().getSubMessage()); // 더 어울릴 수 있는 스타일링 한줄요약
                preferredStyling.getParagraphs().add(vEffect.getDescriptionOfEffect().getMessage()); // 더 어울릴 수 있는 스타일링 설명
            }
        }

        return SelectedReason.builder()
                .reason(reason)
                .preferredStyling(preferredStyling)
                .writtenAbout(writeWrittenAbout(getEffectedBy(faceAnalysisReport, hairStyle)))
                .imgUrls(hairBookService.getHairImgUrlListByHairStyle(hairStyle))
                .build();
    }

    private String getEffectedBy(FaceAnalysisReport faceAnalysisReport, HairStyle hairStyle){
        if(hairStyle.getCategory().equals(Category.LENGTH)) {
            return faceAnalysisReport.getLengthWasEffectedBy();
        }
        else if(hairStyle.getCategory().equals(Category.BANG)){
            return faceAnalysisReport.getBangWasEffectedBy();
        }
        else if(hairStyle.getCategory().equals(Category.LAYERED)){
            return faceAnalysisReport.getLayeredWasEffectedBy();
        }
        return faceAnalysisReport.getPermWasEffectedBy();
    }
    private boolean isDescriptionForReason(SentimentType sentimentType, Boolean isRecommended){
        int ret;
        if(sentimentType.equals(SentimentType.POSITIVE))
            ret = 1;
        else
            ret = -1;
        if(!isRecommended)
            ret *= -1;
        return ret >= 0;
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
