package com.example.hairbackend.presentation.face.response;

import com.example.hairbackend.domain.face.entity.FaceFeature;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


/*
    사용 x
*/
@Getter
@Builder
public class FaceFeatureResponse {
    private String faceLengthType;
    private String faceHeightType;
    private String faceHeightPart;
    private String templeType;
    private String eyesType;
    private String philtrumType;

    public FaceFeatureResponse fromEntity(FaceFeature faceFeature){
        return FaceFeatureResponse.builder()
                .faceLengthType(faceFeature.getFaceLengthType().toString())
                .faceHeightType(faceFeature.getFaceHeightType().toString())
                .faceHeightPart(faceFeature.getFaceHeightPart().toString())
                .templeType(faceFeature.getTempleType().toString())
                .eyesType(faceFeature.getEyesType().toString())
                .philtrumType(faceFeature.getPhiltrumType())
                .build();
    }
}
