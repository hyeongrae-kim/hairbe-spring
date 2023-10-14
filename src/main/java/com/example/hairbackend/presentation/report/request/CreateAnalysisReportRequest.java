package com.example.hairbackend.presentation.report.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateAnalysisReportRequest {
    String username;
    Long analysisFaceId;
    String language;
}
