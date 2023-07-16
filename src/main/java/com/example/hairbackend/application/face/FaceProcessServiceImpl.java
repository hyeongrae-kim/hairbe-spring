package com.example.hairbackend.application.face;

import com.example.hairbackend.domain.face.entity.Enum.*;
import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.entity.FaceFeature;
import com.example.hairbackend.domain.face.service.FaceProcessService;
import com.example.hairbackend.application.report.dto.ProcessedFaceValue;
import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.binary.StringUtils;
import org.springframework.stereotype.Service;

/*
* 추후 무조건 삭제
* */

@Service
@RequiredArgsConstructor
public class FaceProcessServiceImpl implements FaceProcessService {

    // FaceAnalysis 에서 필요한 정보만 빼내서 반환
    @Override
    public ProcessedFaceValue processFaceValue(FaceAnalysis faceAnalysis){
        FaceFeature faceAnalysisFeature = faceAnalysis.getFaceFeature();
        return ProcessedFaceValue.builder()
                .faceShapeType(FaceShapeType.find(faceAnalysisFeature.getJawShape(), faceAnalysisFeature.getCheekbone()))
                .faceLengthType(faceAnalysisFeature.getFaceLengthType())
                .faceRatioType(FaceRatioType.find(faceAnalysisFeature.getFaceHeightType(), faceAnalysis.getFaceFeature().getFaceHeightPart()))
                .faceEyesSizeType(createFaceFeatureType(faceAnalysisFeature.getEyesType()))
                .faceTempleType(faceAnalysisFeature.getTempleType())
                .facePhiltrumType(createFacePhiltrumType(faceAnalysisFeature.getPhiltrumType()))
                .build();
    }

    private FaceEyesSizeType createFaceFeatureType(EyesSizeType eyesType){
        if(StringUtils.equals(eyesType.toString(), "NORMAL")){
            return FaceEyesSizeType.WELL_PROPORTIONED;
        }
        else if(StringUtils.equals(eyesType.toString(), "SMALL")){
            return FaceEyesSizeType.SMALL_EYE;
        }
        return null;
    }
    private FacePhiltrumType createFacePhiltrumType(String philtrumType){
        // 아직 인중 짧은형에 대해서 특별한 처리가 없어 Enum 없음
        if(StringUtils.equals(philtrumType, "NORMAL") || StringUtils.equals(philtrumType, "SHORT")){
            return FacePhiltrumType.WELL_PROPORTIONED;
        }
        else if(StringUtils.equals(philtrumType, "LONG")){
            return FacePhiltrumType.LONG;
        }
        return null;
    }
}
