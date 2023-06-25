package com.example.hairbackend.presentation.report;

import com.example.hairbackend.domain.report.service.SimpleReportService;
import com.example.hairbackend.presentation.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/report")
public class ReportController {
    private final SimpleReportService simpleReportService;

    @PostMapping("/simple/{reportId}")
    public ApiResponse getSimpleReport(@PathVariable Long reportId){
        return ApiResponse.success(simpleReportService.getSimpleReport(reportId));
    }

}
