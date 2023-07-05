package com.example.hairbackend.application.face.dto;

import com.example.hairbackend.domain.face.entity.FaceRatio;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaceRatioDto {
    private Float upperFace;
    private Float midFace;
    private Float lowerFace;
    private Float templeRatio;
    private Float faceWidth;
    private Float faceHeight;
    private Float eyesRatio;
    private Float philtrumRatio;

    public FaceRatio toEntity(){
        return FaceRatio.builder()
                .upperFace(upperFace)
                .midFace(midFace)
                .lowerFace(lowerFace)
                .templeRatio(templeRatio)
                .faceHeight(faceHeight)
                .faceWidth(faceWidth)
                .eyesRatio(eyesRatio)
                .philtrumRatio(philtrumRatio)
                .build();
    }
}