package com.example.hairbackend.presentation.face.response;

import com.example.hairbackend.application.face.dto.FaceRatioDto;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class FaceRatioResponse {
    private Float upperFace;
    private Float midFace;
    private Float lowerFace;
    private Float templeRatio;
    private Float faceWidth;
    private Float faceHeight;
    private Float eyesRatio;
    private Float philtrumRatio;

    public static FaceRatioResponse from(FaceRatioDto faceRatio){
        return FaceRatioResponse.builder()
                .upperFace(faceRatio.getUpperFace())
                .midFace(faceRatio.getMidFace())
                .lowerFace(faceRatio.getLowerFace())
                .templeRatio(faceRatio.getTempleRatio())
                .faceWidth(faceRatio.getFaceWidth())
                .faceHeight(faceRatio.getFaceHeight())
                .eyesRatio(faceRatio.getEyesRatio())
                .philtrumRatio(faceRatio.getPhiltrumRatio())
                .build();
    }
}