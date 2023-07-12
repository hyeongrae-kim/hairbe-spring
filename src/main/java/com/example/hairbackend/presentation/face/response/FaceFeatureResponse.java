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
    private String faceType;
    private String faceHeightType;
    private String faceHeightPart;
    private String templeType;
    private String eyesType;
    private String philtrumType;

    public FaceFeatureResponse fromEntity(FaceFeature faceFeature){
        return FaceFeatureResponse.builder()
                .faceType(faceFeature.getFaceType())
                .faceHeightType(faceFeature.getFaceHeightType())
                .faceHeightPart(faceFeature.getFaceHeightPart())
                .templeType(faceFeature.getTempleType())
                .eyesType(faceFeature.getEyesType())
                .philtrumType(faceFeature.getPhiltrumType())
                .build();
    }
}
