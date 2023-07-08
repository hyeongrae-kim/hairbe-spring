package com.example.hairbackend.application.face.dto;

// 사용자 값 확인하는데 내가 필요한 정보만으로 생성한 객체

import com.example.hairbackend.domain.face.entity.Enum.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProcessedFaceValue {
    private FaceShapeType faceShapeType;
    private FaceLengthType faceLengthType;
    private FaceRatioType faceRatioType;
    private FaceFeatureType faceFeatureType;
    private FacePhiltrumType facePhiltrumType;
    private FaceTempleType faceTempleType;

    @Builder
    ProcessedFaceValue(FaceShapeType faceShapeType, FaceLengthType faceLengthType, FaceRatioType faceRatioType, FaceFeatureType faceFeatureType, FaceTempleType faceTempleType, FacePhiltrumType facePhiltrumType){
        this.faceShapeType = faceShapeType;
        this.faceLengthType = faceLengthType;
        this.faceRatioType = faceRatioType;
        this.faceFeatureType = faceFeatureType;
        this.faceTempleType = faceTempleType;
        this.facePhiltrumType = facePhiltrumType;
    }
}
