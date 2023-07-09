package com.example.hairbackend.application.face;

import com.example.hairbackend.domain.face.entity.Enum.*;
import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.entity.FaceFeature;
import com.example.hairbackend.domain.face.service.FaceProcessService;
import com.example.hairbackend.application.face.dto.ProcessedFaceValue;
import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.binary.StringUtils;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FaceProcessServiceImpl implements FaceProcessService {

    // FaceAnalysis 에서 필요한 정보만 빼내서 반환
    @Override
    public ProcessedFaceValue processFaceValue(FaceAnalysis faceAnalysis){
        FaceFeature faceAnalysisFeature = faceAnalysis.getFaceFeature();
        return ProcessedFaceValue.builder()
                .faceShapeType(createFaceShapeType(faceAnalysisFeature.getJawShape(), faceAnalysisFeature.getCheekbone()))
                .faceLengthType(createFaceLengthType(faceAnalysisFeature.getFaceType()))
                .faceRatioType(createFaceRatioType(faceAnalysisFeature.getFaceHeightPart(), faceAnalysisFeature.getFaceHeightType()))
                .faceFeatureType(createFaceFeatureType(faceAnalysisFeature.getEyesType()))
                .faceTempleType(createFaceTempleType(faceAnalysisFeature.getTempleType()))
                .facePhiltrumType(createFacePhiltrumType(faceAnalysisFeature.getPhiltrumType()))
                .build();
    }

    private FaceShapeType createFaceShapeType(JawShapeType jawShapeType, Boolean cheekbone){
        return FaceShapeType.find(jawShapeType, cheekbone);
    }
    private FaceLengthType createFaceLengthType(String faceLengthType){
        if(StringUtils.equals(faceLengthType, "LONG")){
            return FaceLengthType.LONG;
        }
        else if(StringUtils.equals(faceLengthType, "NORMAL")){
            return FaceLengthType.NORMAL;
        }
        else if(StringUtils.equals(faceLengthType, "SHORT")){
            return FaceLengthType.SHORT;
        }
        return null; // error
    }

    private FaceRatioType createFaceRatioType(String faceHeightPart, String faceHeightType){
        if(StringUtils.equals(faceHeightPart, "UPPER")){ // 상안부
            if(StringUtils.equals(faceHeightType, "LONG"))
                return FaceRatioType.LONG_UPPER;
            else if(StringUtils.equals(faceHeightType, "SHORT"))
                return FaceRatioType.SHORT_UPPER;
        }
        else if(StringUtils.equals(faceHeightPart, "MIDDLE")) { // 중안부
            if(StringUtils.equals(faceHeightType, "LONG"))
                return FaceRatioType.LONG_MIDDLE;
            else if(StringUtils.equals(faceHeightType, "SHORT"))
                return FaceRatioType.SHORT_MIDDLE;
        }
        else if(StringUtils.equals(faceHeightPart, "LOWER")) { // 하안부
            if(StringUtils.equals(faceHeightType, "LONG"))
                return FaceRatioType.LONG_LOWER;
            else if(StringUtils.equals(faceHeightType, "SHORT"))
                return FaceRatioType.SHORT_LOWER;
        }
        else return FaceRatioType.WELL_PROPORTIONED; // 비율 적절
        return null; // error
    }

    private FaceFeatureType createFaceFeatureType(String eyesType){
        if(StringUtils.equals(eyesType, "NORMAL")){
            return FaceFeatureType.WELL_PROPORTIONED;
        }
        else if(StringUtils.equals(eyesType, "SMALL")){
            return FaceFeatureType.SMALL_EYE;
        }
        return null;
    }

    private FaceTempleType createFaceTempleType(String templeType){
         if(StringUtils.equals(templeType, "NORMAL")){
            return FaceTempleType.WELL_PROPORTIONED;
        }
        else if(StringUtils.equals(templeType, "WIDE")){
            return FaceTempleType.WIDE;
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
