package com.example.hairbackend.presentation.report.response;

import com.example.hairbackend.domain.report.dto.DetailReport;
import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class UserFaceAnalysisResultsResponse {
    private Long id;
    private String title;
    private String imgUrl;

    public static UserFaceAnalysisResultsResponse fromEntity(UserFaceAnalysisResults userFaceAnalysisResults){
        return UserFaceAnalysisResultsResponse.builder()
                .id(userFaceAnalysisResults.getId())
                .title(userFaceAnalysisResults.getFaceShapeReport().getName())
                .imgUrl(userFaceAnalysisResults.getFaceShapeReport().getImgUrl())
                .build();
    }
}
