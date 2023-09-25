package com.example.hairbackend.application.analysisFace.dto;

import com.example.hairbackend.domain.analysisFace.entity.FaceFeature;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaceFeatureDto {
    private String faceType;
    private String faceHeightType;
    private String faceHeightPart;
    private String templeType;
    private String eyesType;
    private String philtrumType;

    public FaceFeature toEntity(){
        return FaceFeature.builder()
                .faceType(faceType)
                .faceHeightType(faceHeightType)
                .faceHeightPart(faceHeightPart)
                .templeType(templeType)
                .eyesType(eyesType)
                .philtrumType(philtrumType)
                .build();
    }
}
