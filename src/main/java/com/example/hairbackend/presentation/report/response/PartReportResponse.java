package com.example.hairbackend.presentation.report.response;

import com.example.hairbackend.domain.report.entity.PartReport;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class PartReportResponse {

    // url 여러개..
    private String imgUrl;
    private String title;
    private String description;
    public static PartReportResponse fromEntity(PartReport partReport){
        return PartReportResponse.builder()
                .imgUrl(partReport.getImgUrl())
                .title(partReport.getTitle())
                .description(partReport.getDescription())
                .build();
    }
}