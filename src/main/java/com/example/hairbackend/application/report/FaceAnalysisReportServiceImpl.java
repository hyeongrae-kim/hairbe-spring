package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.face.entity.Enum.*;
import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.face.service.FaceProcessService;
import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.Enum.SentimentType;
import com.example.hairbackend.domain.report.dto.*;
import com.example.hairbackend.domain.report.entity.*;
import com.example.hairbackend.domain.report.repository.*;
import com.example.hairbackend.domain.report.service.FaceAnalysisReportService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        List<FaceAnalysisReport> faceAnalysisReportList = faceAnalysisReportRepository.findByUserIdOrderByCreatedDateDesc(user.getId());

//        List<FaceAnalysisReport> faceAnalysisReportList = user.getFaceAnalysisReportList();
//        // 가장 최신순으로 정렬해서 반환
//        faceAnalysisReportList.sort(new Comparator<FaceAnalysisReport>() {
//            @Override
//            public int compare(FaceAnalysisReport o1, FaceAnalysisReport o2) {
//                return o2.getCreatedDate().compareTo(o1.getCreatedDate());
//            }
//        });
        return faceAnalysisReportList;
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
    public FaceAnalysisReportDto createFaceAnalysisReportDto(Long userFaceAnalysisResultsId){
        FaceAnalysisReport faceAnalysisReport = faceAnalysisReportRepository.findById(userFaceAnalysisResultsId);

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
        // RecommendedStyles 를 채우는 노가다 작업
        // 1. 기장 추천

        return null;
    }

    private StylesToAvoid writeStylesToAvoid(FaceAnalysisReport faceAnalysisReport){
        // StylesToAvoid 를 채우는 노가다 작업

        return null;
    }



}
