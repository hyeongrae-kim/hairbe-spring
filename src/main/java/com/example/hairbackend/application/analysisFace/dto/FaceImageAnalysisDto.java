package com.example.hairbackend.application.analysisFace.dto;

import com.example.hairbackend.domain.analysisFace.entity.FaceAnalysis;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FaceImageAnalysisDto {
    private FaceRatioDto faceRatio;
    private FacePointDto facePoint;
    private String imgPath;

    public static FaceImageAnalysisDto of(FaceAnalysis faceAnalysis, String imgPath){
        return FaceImageAnalysisDto.builder()
                .faceRatio(FaceRatioDto.from(faceAnalysis.getFaceRatio()))
                .facePoint(FacePointDto.fromEntity(faceAnalysis.getFacePoint()))
                .imgPath(imgPath)
                .build();
    }
}
