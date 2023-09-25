package com.example.hairbackend.presentation.report.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SearchAnalysisReportRequest {
    String username;
    Long faceAnalysisReportId;
}
