package com.example.hairbackend.presentation.report.response;

import com.example.hairbackend.application.report.dto.FaceAnalysisReportDto;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class DetailReportResponse {
    private PartReportResponse faceShapeReport;
    private PartReportResponse faceRatioReport;
    private PartReportResponse faceFeatureReport;

    public static DetailReportResponse fromEntity(FaceAnalysisReportDto faceAnalysisReportDTO){
        return DetailReportResponse.builder()
                .faceShapeReport(PartReportResponse.fromEntity(faceAnalysisReportDTO.getFaceShapeReportDto()))
                .build();
    }
}
