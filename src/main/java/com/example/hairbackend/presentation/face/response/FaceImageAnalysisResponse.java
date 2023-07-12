package com.example.hairbackend.presentation.face.response;

import com.example.hairbackend.application.face.dto.FaceImageAnalysisDto;
import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class FaceImageAnalysisResponse {
    private FaceRatioResponse faceRatio;
    private FacePointResponse facePoint;
    private String imgPath;

    public static FaceImageAnalysisResponse from(FaceImageAnalysisDto dto){
        return FaceImageAnalysisResponse.builder()
                .faceRatio(FaceRatioResponse.from(dto.getFaceRatio()))
                .facePoint(FacePointResponse.from(dto.getFacePoint()))
                .imgPath(dto.getImgPath())
                .build();
    }

    public void updateImgPath(String imgPath){
        this.imgPath = imgPath;
    }

}
