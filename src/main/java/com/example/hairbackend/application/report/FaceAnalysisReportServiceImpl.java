package com.example.hairbackend.application.report;

import com.example.hairbackend.application.report.dto.*;
import com.example.hairbackend.domain.analysisFace.entity.FaceAnalysis;
import com.example.hairbackend.domain.analysisFace.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.Enum.SentimentType;
import com.example.hairbackend.domain.hair.service.HairBookService;
import com.example.hairbackend.domain.report.entity.*;
import com.example.hairbackend.domain.report.entity.comparator.HairStyleScoreComparator;
import com.example.hairbackend.domain.report.entity.embeddable.RecommendedStyles;
import com.example.hairbackend.domain.report.entity.embeddable.SelectedStyles;
import com.example.hairbackend.domain.report.entity.embeddable.StylesToAvoid;
import com.example.hairbackend.domain.report.repository.*;
import com.example.hairbackend.domain.report.service.FaceAnalysisReportService;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static com.example.hairbackend.application.report.util.TextGeneratorUtil.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class FaceAnalysisReportServiceImpl implements FaceAnalysisReportService {
    private final UserRepository userRepository;
    private final FaceAnalysisRepository faceAnalysisRepository;
    private final FaceAnalysisReportRepository faceAnalysisReportRepository;
    private final ValidDescriptionOfEffectRepository validDescriptionOfEffectRepository;
    private final EffectOfStyleRepository effectOfStyleRepository;
    private final DescriptionOfEffectRepository descriptionOfEffectRepository;
    private final FaceShapeReportRepository faceShapeReportRepository;
    private final FaceRatioReportRepository faceRatioReportRepository;
    private final FaceEyesReportRepository faceEyesReportRepository;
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

        /* 안넣어도 될것같지만 혹시모르니 검증 추가 */
        if (faceAnalysis.getUser().getId() != user.getId()){
            throw new RuntimeException("잘못된 접근입니다.");
        }

        // 1. FaceAnalysis 에서 불필요한 값 정제
        ProcessedFaceValue processedFaceValue = ProcessedFaceValue.from(faceAnalysis.getFaceFeature());

        // 2. 사용자 얼굴 값 계산, 저장
        FaceAnalysisReport faceAnalysisReport = createFaceAnalysisReport(user, processedFaceValue,faceAnalysis);

        // 3. 추천 / 비추천 스타일에 대해 유효한 효과 / 효과 설명 (DescriptionOfEffect) -> ValidDescriptionEffect 에 저장
        List<HairStyle> selectedStyles = faceAnalysisReport.getSelectedStyles().toHairStyleList();
        saveValidDescriptionOfEffect(selectedStyles, processedFaceValue, faceAnalysisReport, user.getLanguage());

        // 3. FaceAnalysisReportDto 로 변환해서 반환
        return FaceAnalysisReportDto.from(faceAnalysisReport,writeRecommendedStyle(faceAnalysisReport, user.getLanguage()),writeStylesToAvoid(faceAnalysisReport, user.getLanguage()));
    }


    @Override
    public FaceAnalysisReportDto getFaceAnalysisReport(String username, Long userFaceAnalysisResultsId) {
        User user = userRepository.findByName(username);
        FaceAnalysisReport faceAnalysisReport = faceAnalysisReportRepository.findByIdAndUserName(userFaceAnalysisResultsId, username);
        return FaceAnalysisReportDto.from(faceAnalysisReport,writeRecommendedStyle(faceAnalysisReport, user.getLanguage()),writeStylesToAvoid(faceAnalysisReport, user.getLanguage()));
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
    public FaceAnalysisReport createFaceAnalysisReport(User user, ProcessedFaceValue processedFaceValue, FaceAnalysis faceAnalysis){
        // 추천 / 비추천 헤어스타일 선별
        SelectedStyles selectedStyles = selectStyles(processedFaceValue, user.getLanguage());

        // 얼굴형 ~ 인중 결과보고서 알맞게 초기화
        FaceAnalysisReport faceAnalysisReport = FaceAnalysisReport.builder()
                .user(user)
                .faceShapeReport(faceShapeReportRepository.findByType(processedFaceValue.getFaceShapeType(), processedFaceValue.getFaceLengthType(), user.getLanguage()))
                .faceRatioReport(faceRatioReportRepository.findByType(processedFaceValue.getFaceRatioType(), user.getLanguage()))
                .faceEyesReport(faceEyesReportRepository.findByType(processedFaceValue.getFaceEyesSizeType(), user.getLanguage()))
                .faceTempleReport(faceTempleReportRepository.findByType(processedFaceValue.getFaceTempleType(), user.getLanguage()))
                .facePhiltrumReport(facePhiltrumReportRepository.findByType(processedFaceValue.getFacePhiltrumType(), user.getLanguage()))
                .selectedStyles(selectedStyles)
                .faceAnalysis(faceAnalysis)
                .build();

        // 이번 검사 id 값 반환
        return faceAnalysisReportRepository.save(faceAnalysisReport);
    }

    /**
     * ======= create() . createFaceAnalysisReport() . selectStyles() =======
     * @param face_val
     * @return
     */
    private SelectedStyles selectStyles(ProcessedFaceValue face_val, Language language){
        List<EffectOfStyle> effects = effectOfStyleRepository.findByLanguage(language);
        // 모든 헤어스타일 MAP 에 삽입, 점수는 1.0으로 초기화
        Map<HairStyle, Float> scoreProduct = initScoreMap();
        // 모든 효과에 대한 점수를 계산하며, 유효하다면 같은 헤어스타일에 대해 누적곱을 진행한다.
        for(EffectOfStyle effect : effects) {
            Float score = calculateEffectScore(face_val, effect);
            // 1이 아닌 값
            if (!(isValidEffect(effect, score)))
                continue;
            // 점수 누적 계산 ->
            scoreProduct.replace(effect.getHairStyle(), scoreProduct.get(effect.getHairStyle()) * score);
        }

        // 같은 헤어스타일에 대한 점수 누적 곱이 끝났으니 Map -> List 변경
        List<HairStyleScore> scoreList = Arrays.stream(HairStyle.values())
                .map(hairStyle -> new HairStyleScore(hairStyle, scoreProduct.get(hairStyle)))
                .collect(Collectors.toList());

        // 추천되는 헤어 골라주는 메서드 - 긴머리, 레이어드 컷, 펌
        RecommendedStyles recommendedStyles = recommendStyles(scoreList, face_val, language);
        // 피해야하는 헤어
        StylesToAvoid stylesToAvoid = selectStylesToAvoid(scoreList, face_val, language);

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

    //
    private RecommendedStyles recommendStyles(List<HairStyleScore> scores, ProcessedFaceValue processedFaceValue, Language language){
        HairStyle bestInLength = pickBestInCategory(Category.LENGTH, scores);
        HairStyle bestInBang = pickBestInCategory(Category.BANG, scores);
        HairStyle bestInLayered = pickBestInCategory(Category.LAYERED, scores);
        HairStyle bestInPerm = pickBestInCategory(Category.PERM, scores);
        return RecommendedStyles.builder()
                .length(bestInLength)
                .lengthWasEffectedBy(writeEffectedBy(bestInLength, processedFaceValue, language))
                .bang(bestInBang)
                .bangWasEffectedBy(writeEffectedBy(bestInBang, processedFaceValue, language))
                .layered(bestInLayered)
                .layeredWasEffectedBy(writeEffectedBy(bestInLayered, processedFaceValue, language))
                .perm(bestInPerm)
                .permWasEffectedBy(writeEffectedBy(bestInPerm, processedFaceValue, language))
                .build();
    }

    private HairStyle pickBestInCategory(Category category, List<HairStyleScore> scores){
        List<HairStyleScore> sameCategoryScores = scores.stream().filter(self->self.getHairStyle().getCategory().equals(category)).collect(Collectors.toList());
        sameCategoryScores.sort(new HairStyleScoreComparator().reversed());
        return sameCategoryScores.get(0).getHairStyle();
    }

    private StylesToAvoid selectStylesToAvoid(List<HairStyleScore> scores, ProcessedFaceValue processedFaceValue, Language language){
        HairStyle worstStyle = pickWorstInAll(0, scores);
        HairStyle secondWorstStyle = pickWorstInAll(1, scores);
        return StylesToAvoid.builder()
                .worstStyle(worstStyle)
                .worstWasEffectedBy(writeEffectedBy(worstStyle, processedFaceValue, language))
                .secondWorstStyle(secondWorstStyle)
                .secondWorstWasEffectedBy(writeEffectedBy(secondWorstStyle, processedFaceValue, language))
                .build();
    }


    private HairStyle pickWorstInAll(int worstIdx, List<HairStyleScore> scores){
        List<HairStyleScore> allScores = scores;
        allScores.sort(new HairStyleScoreComparator());
        return allScores.get(worstIdx).getHairStyle();
    }

    // ~~에 의해 영향을 받았어요
    private String writeEffectedBy(HairStyle hairStyle, ProcessedFaceValue processedFaceValue, Language language){
        // 사용자가 어울리는 헤어 받음 -> 긴머리 -> 긴머리 골라진 이유 다시 확인 -> 짧은 얼굴에 긴중안부 -> 이유 확인
        List<String> faceFeatureNames = new ArrayList<>();
        List<EffectOfStyle> effects = effectOfStyleRepository.findAllByHairStyle(hairStyle);
        for(EffectOfStyle effect : effects){
            Float effectScore = calculateEffectScore(processedFaceValue, effect);
            if(!isValidEffect(effect, effectScore))
                continue;
            faceFeatureNames.addAll(getValidFaceFeature(processedFaceValue, effect, language)) ;
        }
        // 중복된 얼굴 특징 제거
        Set<String> set = new HashSet<>(faceFeatureNames);
        String effectedBy= String.join(", ", set);
        return effectedBy;
    }


    // 각 효과별 사용자의 얼굴 특징에 맞게 점수 계산
    private Float calculateEffectScore(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues){
        float result = 1.0F;
        for (ValidFaceFeature feature : ValidFaceFeature.values()) {
            result *= feature.getEffectScore(processedFaceValue, effectValues);
        }
        return result;
    }

    // ('짧은 얼굴', '옆 턱'가 영향을 미쳤어요) - 어떠한 얼굴 특징으로 인해 헤어가 추천되었는지 요소들을 String List 로 반환해주는 함수
    private List<String> getValidFaceFeature(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues, Language language){
        List<String> ret = new ArrayList<>();
        for (ValidFaceFeature feature : ValidFaceFeature.values()) {
            if (feature.isValidFeature(processedFaceValue, effectValues)) {
                ret.add(feature.getMessage(language));
            }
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
    private void saveValidDescriptionOfEffect(List<HairStyle> hairStyles, ProcessedFaceValue processedFaceValue, FaceAnalysisReport faceAnalysisReport, Language language){
        List<ValidDescriptionOfEffect> validDescriptionOfEffects = new ArrayList<>();
        for(HairStyle hairStyle : hairStyles){
            List<EffectOfStyle> effects = effectOfStyleRepository.findAllAndDescriptionByHairStyle(hairStyle, language);
            for(EffectOfStyle effect : effects){
                Float effectScore = calculateEffectScore(processedFaceValue, effect);
                if(!isValidEffect(effect, effectScore))
                    continue;
                ValidDescriptionOfEffect validDescriptionOfEffect = ValidDescriptionOfEffect.of(faceAnalysisReport, effect.getDescriptionOfEffect());
                faceAnalysisReport.addValidDescriptionOfEffect(validDescriptionOfEffect);
                validDescriptionOfEffects.add(validDescriptionOfEffect);
            }
        }
        validDescriptionOfEffectRepository.saveAll(validDescriptionOfEffects);
    }


    // 추후 특정 헤어가 선택된 경우에 대해서만 유효한 효과를 확인하는 로직 적용되면 들어갈 예정
//    private boolean isValidEffectOnSpecificHairStyle(EffectOfStyle effect, HairStyle hairStyle){
//        if(effect.getValidOnSpecificLength() == null)
//            return true;
//        return hairStyle.equals(effect.getValidOnSpecificLength());
//    }

    /**
     * FaceAnalysisReportDto . RecommendedStyles 을 반환
     */
    private RecommendedStylesDto writeRecommendedStyle(FaceAnalysisReport faceAnalysisReport, Language language){
        return RecommendedStylesDto.builder()
                .length(writeRecommendedStyleAndReason(faceAnalysisReport, Category.LENGTH, language))
                .bang(writeRecommendedStyleAndReason(faceAnalysisReport, Category.BANG, language))
                .layered(writeRecommendedStyleAndReason(faceAnalysisReport, Category.LAYERED, language))
                .perm(writeRecommendedStyleAndReason(faceAnalysisReport, Category.PERM, language))
                .build();
    }

    /**
     * FaceAnalysisReportDto . StylesToAvoid 를 반환
     */
    private StylesToAvoidDto writeStylesToAvoid(FaceAnalysisReport faceAnalysisReport, Language language){

        return StylesToAvoidDto.builder()
                .worst(writeAvoidedStyleAndReason(faceAnalysisReport, 1,language))
                .secondWorst(writeAvoidedStyleAndReason(faceAnalysisReport, 2,language))
                .build();
    }

    /**
     * FaceAnalysisReportDto . RecommendedStyles . SelectedStyleAndReason 을 반환
     */
    private SelectedStyleAndReason writeRecommendedStyleAndReason(FaceAnalysisReport faceAnalysisReport, Category category, Language language){
        RecommendedStyles recommendedStyles = faceAnalysisReport.getSelectedStyles().getRecommendedStyles();
        HairStyle hairStyle = recommendedStyles.getRecommendedHair(category);
        SelectedReason selectedReason = writeSelectedReason(faceAnalysisReport, hairStyle, true, language);

        return SelectedStyleAndReason.builder()
                .hairStyleCode(hairStyle) // getRecommendedHair
                .styleName(hairStyle.getName(language))
                .effectedBy(generateEffectedByText(recommendedStyles.getRecommendedEffectedBy(category),language))
                .imgUrl(getSingleImgUrl(selectedReason.getImgUrls()))
                .selectedReason(selectedReason)
                .build();
    }


    /**
     * FaceAnalysisReportDto . StylesToAvoid . SelectedStyleAndReason 을 반환
     */
    private SelectedStyleAndReason writeAvoidedStyleAndReason(FaceAnalysisReport faceAnalysisReport, int worstRank, Language language){
        StylesToAvoid stylesToAvoid = faceAnalysisReport.getSelectedStyles().getStylesToAvoid();
        SelectedReason selectedReason = writeSelectedReason(faceAnalysisReport, getWorstHair(stylesToAvoid, worstRank), false, language);

        return SelectedStyleAndReason.builder()
                .hairStyleCode(getWorstHair(stylesToAvoid, worstRank)) // getRecommendedHair
                .styleName(getWorstHair(stylesToAvoid, worstRank).getName(language))
                .effectedBy(generateEffectedByText(getWorstEffectedBy(stylesToAvoid, worstRank), language))
                .imgUrl(getSingleImgUrl(selectedReason.getImgUrls()))
                .selectedReason(selectedReason)
                .build();
    }

    private HairStyle getWorstHair(StylesToAvoid stylesToAvoid, int worstRank){
        if(worstRank == 1){
            return stylesToAvoid.getWorstStyle();
        }
        return stylesToAvoid.getSecondWorstStyle();
    }

    private String getWorstEffectedBy(StylesToAvoid stylesToAvoid, int worstRank){
         if(worstRank == 1){
            return stylesToAvoid.getWorstWasEffectedBy();
        }
        return stylesToAvoid.getSecondWorstWasEffectedBy();
    }


    private String getSingleImgUrl(List<String> imgUrls){
        if(imgUrls.isEmpty())
            return null;
        return imgUrls.get(0);
    }

    /**
     * FaceAnalysisReportDto . RecommendedStyles / StylesToAvoid . SelectedStyleAndReason . SelectedReason 을 반환
    */
    private SelectedReason writeSelectedReason(FaceAnalysisReport faceAnalysisReport, HairStyle hairStyle, Boolean isRecommended, Language language){
        List<ValidDescriptionOfEffect> validDescriptionOfEffectList =
                faceAnalysisReport.getValidDescriptionOfEffects().stream()
                .filter(self->self.getDescriptionOfEffect().getEffectOfStyle().getHairStyle().equals(hairStyle))
                .collect(Collectors.toList());

        SelectedReasonBody reason = SelectedReasonBody.builder()
                .title(generateReasonTitle(hairStyle.getName(language), isRecommended, language))
                .build();

        SelectedReasonBody preferredStyling = SelectedReasonBody.builder()
                .title(generatePreferredStylingTitle(hairStyle.getName(language), isRecommended, language)).build();

        for (ValidDescriptionOfEffect validEffect : validDescriptionOfEffectList) {
            DescriptionOfEffect descriptionOfEffect = validEffect.getDescriptionOfEffect();
            SentimentType sentimentType = descriptionOfEffect.getEffectOfStyle().getSentimentType();
            SelectedReasonBody selectedBody;
            // 추천하는 이유 + 보안점
            if (Boolean.TRUE.equals(isRecommended)) {
                selectedBody = (sentimentType.equals(SentimentType.POSITIVE)) ? reason : preferredStyling;
                selectedBody.addSummery(descriptionOfEffect.getSubMessageForRecommended());
                selectedBody.addParagraph(descriptionOfEffect.getMessageForRecommended());
            }
            // 비추하는 이유 + 보안점
            else {
                selectedBody = (sentimentType.equals(SentimentType.NEGATIVE)) ? reason : preferredStyling;
                selectedBody.addSummery(descriptionOfEffect.getSubMessageForToAvoid());
                selectedBody.addParagraph(descriptionOfEffect.getMessageForToAvoid());
            }
        }

        SelectedStyles selectedStyles= faceAnalysisReport.getSelectedStyles();
        return SelectedReason.builder()
                .reason(reason)
                .preferredStyling(preferredStyling)
                .writtenAbout(generateWrittenAboutText(selectedStyles.getEffectedBy(hairStyle), language))
                .imgUrls(hairBookService.getHairImgUrlListByHairStyle(hairStyle))
                .build();
    }
}
