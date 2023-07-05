package com.example.hairbackend.presentation.report.response;

import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class PartReportResponse {

    // url 여러개..
    private String imgUrl;
    private String title;
    private String description;
    public static PartReportResponse fromEntity(FaceShapeReport faceShapeReport){
        return PartReportResponse.builder()
                .imgUrl(faceShapeReport.getImgUrl())
                .title(faceShapeReport.getTitle())
                .description(faceShapeReport.getDescription())
                .build();
    }
}