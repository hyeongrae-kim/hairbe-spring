package com.example.hairbackend.presentation.report.response;

import com.example.hairbackend.domain.report.entity.DetailReport;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class DetailReportResponse {
    private PartReportResponse faceShapeReport;
    private PartReportResponse faceRatioReport;
    private PartReportResponse faceFeatureReport;

    public static DetailReportResponse fromEntity(DetailReport detailReport){
        return DetailReportResponse.builder()
                .faceShapeReport(PartReportResponse.fromEntity(detailReport.getFaceShapeReport()))
                .build();
    }
}
