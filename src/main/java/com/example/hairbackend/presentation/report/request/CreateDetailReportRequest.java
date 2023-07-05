package com.example.hairbackend.presentation.report.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateDetailReportRequest {
    String username;
    Long analysisFaceId;
}
