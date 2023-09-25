package com.example.hairbackend.application.report.dto;

// 사용자 값 확인하는데 내가 필요한 정보만으로 생성한 객체

import com.example.hairbackend.domain.analysisFace.entity.Enum.*;
import com.example.hairbackend.domain.analysisFace.entity.FaceFeature;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.commons.codec.binary.StringUtils;

@Getter
@NoArgsConstructor
public class ProcessedFaceValue {
    private FaceShapeType faceShapeType;
    private FaceLengthType faceLengthType;
    private FaceRatioType faceRatioType;
    private FaceEyesSizeType faceEyesSizeType;
    private FacePhiltrumType facePhiltrumType;
    private FaceTempleType faceTempleType;

    @Builder
    ProcessedFaceValue(FaceShapeType faceShapeType, FaceLengthType faceLengthType, FaceRatioType faceRatioType, FaceEyesSizeType faceEyesSizeType, FaceTempleType faceTempleType, FacePhiltrumType facePhiltrumType){
        this.faceShapeType = faceShapeType;
        this.faceLengthType = faceLengthType;
        this.faceRatioType = faceRatioType;
        this.faceEyesSizeType = faceEyesSizeType;
        this.faceTempleType = faceTempleType;
        this.facePhiltrumType = facePhiltrumType;
    }

    public static ProcessedFaceValue from(FaceFeature faceFeature){
        return ProcessedFaceValue.builder()
                .faceShapeType(faceFeature.getFaceShapeType())
                .faceLengthType(faceFeature.getFaceLengthType())
                .faceRatioType(FaceRatioType.find(faceFeature.getFaceHeightType(), faceFeature.getFaceHeightPart()))
                .faceEyesSizeType(createFaceFeatureType(faceFeature.getEyesType()))
                .faceTempleType(faceFeature.getTempleType())
                .facePhiltrumType(createFacePhiltrumType(faceFeature.getPhiltrumType()))
                .build();
    }

    // 사용하는 곳이 여러곳 있어서 어쩔수 없이 둠; 곧 삭제
    private static FaceEyesSizeType createFaceFeatureType(EyesSizeType eyesType){
        if(StringUtils.equals(eyesType.toString(), "NORMAL")){
            return FaceEyesSizeType.WELL_PROPORTIONED;
        }
        else if(StringUtils.equals(eyesType.toString(), "SMALL")){
            return FaceEyesSizeType.SMALL_EYE;
        }
        return null;
    }
    private static FacePhiltrumType createFacePhiltrumType(String philtrumType){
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
