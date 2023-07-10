package com.example.hairbackend.presentation.report.response;

import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class UserFaceAnalysisResultsResponse {
    private Long id;
    private String title;
    private String imgUrl;

    public static UserFaceAnalysisResultsResponse fromEntity(FaceAnalysisReport faceAnalysisReport){
        return UserFaceAnalysisResultsResponse.builder()
                .id(faceAnalysisReport.getId())
                .title(faceAnalysisReport.getFaceShapeReport().getName())
                .imgUrl(faceAnalysisReport.getFaceShapeReport().getImgUrl())
                .build();
    }
}
