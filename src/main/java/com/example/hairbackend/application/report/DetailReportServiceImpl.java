package com.example.hairbackend.application.report;

import com.example.hairbackend.application.face.dto.SelectedStyleDetailedInfo;
import com.example.hairbackend.domain.face.entity.Enum.*;
import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.face.service.FaceProcessService;
import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.Enum.SentimentType;
import com.example.hairbackend.application.face.dto.ProcessedFaceValue;
import com.example.hairbackend.domain.report.dto.DetailReport;
import com.example.hairbackend.domain.report.dto.RecommendedStyles;
import com.example.hairbackend.domain.report.dto.StylesToAvoid;
import com.example.hairbackend.domain.report.entity.*;
import com.example.hairbackend.domain.report.repository.*;
import com.example.hairbackend.domain.report.service.DetailReportService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DetailReportServiceImpl implements DetailReportService {
    private final FaceProcessService faceProcessService;
    private final UserRepository userRepository;
    private final FaceAnalysisRepository faceAnalysisRepository;
    private final UserFaceAnalysisResultRepository userFaceAnalysisResultRepository;
    private final UserValidEffectsRepository userValidEffectsRepository;
    private final EffectOfStyleRepository effectOfStyleRepository;
    private final DescriptionOfEachEffectRepository descriptionOfEachEffectRepository;
    private final FaceShapeReportRepository faceShapeReportRepository;
    private final FaceRatioReportRepository faceRatioReportRepository;
    private final FaceFeatureReportRepository faceFeatureReportRepository;
    private final FaceTempleReportRepository faceTempleReportRepository;
    private final FacePhiltrumReportRepository facePhiltrumReportRepository;


    @Override
    public DetailReport create(String username, Long analysisFaceId) {
        User user = userRepository.findByName(username);
        FaceAnalysis faceAnalysis = faceAnalysisRepository.findById(analysisFaceId);

        // 1. FaceAnalysis 에서 불필요한 값 정제
        ProcessedFaceValue processedFaceValue = faceProcessService.processFaceValue(faceAnalysis);

        // 2. 사용자 얼굴 값 계산, 저장
        Long userFaceAnalysisResultsId = createResults(user, processedFaceValue);

        // 3. DetailReport Dto 로 변환해서 반환
        return createDetailReport(userFaceAnalysisResultsId);
    }

    /**
     * 사용자 이름 받아 사용자의 과거 검사 기록(UserFaceAnalysisResults)의 값을 리스트로 반환
     * @param username
     * @return
     */
    @Override
    public List<UserFaceAnalysisResults> getAllUserFaceAnalysisResults(String username){
        User user = userRepository.findByName(username);
        // 사용자의 모든 과거 검사 결과값 id를 반환
        List<UserFaceAnalysisResults> userFaceAnalysisResultsList = userFaceAnalysisResultRepository.findAllByUserId(user.getId());
        // 가장 최신순으로 정렬해서 반환
        userFaceAnalysisResultsList.sort(new Comparator<UserFaceAnalysisResults>() {
            @Override
            public int compare(UserFaceAnalysisResults o1, UserFaceAnalysisResults o2) {
                return o2.getCreatedDate().compareTo(o1.getCreatedDate());
            }
        });
        return userFaceAnalysisResultsList;
    }

    // 사용자 얼굴형 검사 결과 생성, 저장 후 id 반환
    public Long createResults(User user, ProcessedFaceValue processedFaceValue){

        // 2. UserFaceAnalysisResults 생성, 저장 (1. 얼굴형 ~ 인중길이 까지 각 파트별 결과보고서 결정)
        UserFaceAnalysisResults userFaceAnalysisResults = userFaceAnalysisResultRepository.save(UserFaceAnalysisResults.builder()
                .user(user)
                .faceShapeReport(faceShapeReportRepository.getFaceShapeReportByType(processedFaceValue.getFaceShapeType(), processedFaceValue.getFaceLengthType()))
                .faceRatioReport(faceRatioReportRepository.getFaceRatioReportByType(processedFaceValue.getFaceRatioType()))
                .faceFeatureReport(faceFeatureReportRepository.getFaceFeatureReportByType(processedFaceValue.getFaceFeatureType()))
                .faceTempleReport(faceTempleReportRepository.getFaceTempleReportByType(processedFaceValue.getFaceTempleType()))
                .facePhiltrumReport(facePhiltrumReportRepository.getFacePhiltrumReportByType(processedFaceValue.getFacePhiltrumType()))
                .build()
        );

        // 3. 모든 스타일별 효과에 대해 유효한 효과들 계산 후 UserValidEffects 에 저장
        List<EffectOfStyle> allEffects = effectOfStyleRepository.getAllEffectOfStyle();
//        List<UserValidEffects> validEffectsOnLength = new ArrayList<>();
        for(EffectOfStyle effect : allEffects){
            Float effectScore = calculateEffectScore(processedFaceValue, effect);
            // 기장에 대해서만 값 가져옴
            if(isValidEffect(effect, effectScore) && effect.getHairStyle().getCategory().equals(Category.LENGTH)){
                validEffectsOnLength.add(UserValidEffects.builder().build());
            }
        }
        // 기장 중 가장 괜찮은 것은 어떤 것인지 검사
        HairStyle bestInLength;
        for(EffectOfStyle effect : allEffects){
            Float effectScore = calculateEffectScore(processedFaceValue, effect);
            // 유효한지 확인
            if(isValidEffect(effect, effectScore) && isValidEffectOnSpecificHairStyle(effect, bestInLength)){
                userValidEffectsRepository.save(UserValidEffects.builder()
                        .userFaceAnalysisResults(userFaceAnalysisResults)
                        .effectOfStyle(effect)
                        .build());
            }
        }
        // 이번 검사 id 값 반환
        return userFaceAnalysisResults.getId();
    }



    // 유효한 효과인지 확인
    private boolean isValidEffect(EffectOfStyle effect, Float effectScore){
         if((effect.getSentimentType().equals(SentimentType.NEGATIVE) && effectScore < 1.0)
                || (effect.getSentimentType().equals(SentimentType.POSITIVE) && effectScore > 1.0))
             return true;
         return false;
    }

    private boolean isValidEffectOnSpecificHairStyle(EffectOfStyle effect, HairStyle hairStyle){
        if(effect.getValidOn() == null)
            return true;
        if(hairStyle.getName().contains(effect.getValidOn()))
            return true;
        return false;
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
        if(jst.equals(JawShapeType.SQUARE) || jst.equals(JawShapeType.DIAMOND){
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

    // DetailReport DTO 생성해서 반환
    @Override
    public DetailReport createDetailReport(Long userFaceAnalysisResultsId){
        UserFaceAnalysisResults userFaceAnalysisResults = userFaceAnalysisResultRepository.findById(userFaceAnalysisResultsId);

        // id로 userValidEffects 모두 조회해오기.
        List<UserValidEffects> userValidEffects = userValidEffectsRepository.findByResultsId(userFaceAnalysisResultsId);


        // 1.얼굴형 ~ 5.인중까지는 그대로
        // 헤어 추천 / 비추천은 작성해서
        return DetailReport.builder()
                .faceShapeReport(userFaceAnalysisResults.getFaceShapeReport())
                .faceRatioReport(userFaceAnalysisResults.getFaceRatioReport())
                .faceFeatureReport(userFaceAnalysisResults.getFaceFeatureReport())
                .facePhiltrumReport(userFaceAnalysisResults.getFacePhiltrumReport())
                .faceTempleReport(userFaceAnalysisResults.getFaceTempleReport())
                .recommendedStyles(recommendStyles(userValidEffects))
                .stylesToAvoid(selectStylesToAvoid(userValidEffects))
                .build();
    }

    private RecommendedStyles recommendStyles(List<UserValidEffects> userValidEffects){
        SelectedStyleDetailedInfo length = getSSDInfo(userValidEffects.stream().filter(self->self.getEffectOfStyle().getHairStyle().getCategory().equals(Category.LENGTH)).collect(Collectors.toList()), pro);
        // UserValidEffects에서 id 조회해서 유효한 값 모조리 긁어온 다음, -> 리스트
        // 각 값이 가진 속성에 맞게 RecommendStyles 채워서 반환

        // 가진 값 계산하는 함수도 따로 빼서

        // 기장 추천
        // 앞머리 추천
        // 레이어드 추천
        // 펌 추천


    }

    private HairStyle getBestStyleInCategory(List<UserValidEffects> userValidEffects){
        for(UserValidEffects effects : userValidEffects){

        }
    }

    private SelectedStyleDetailedInfo getSSDInfo(List<UserValidEffects> userValidEffects, ProcessedFaceValue processedFaceValue){

    }

    private StylesToAvoid selectStylesToAvoid(List<UserValidEffects> userValidEffects){

        // 뒤에서 가장 최악 2개 고르기
    }



}
