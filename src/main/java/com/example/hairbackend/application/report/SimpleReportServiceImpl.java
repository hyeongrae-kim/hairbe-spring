package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.common.exception.SimpleReportNotFoundException;
import com.example.hairbackend.domain.report.entity.SimpleReport;
import com.example.hairbackend.domain.report.repository.SimpleReportRepository;
import com.example.hairbackend.domain.report.service.SimpleReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SimpleReportServiceImpl implements SimpleReportService {
    private final SimpleReportRepository simpleReportRepository;
    @Override
    public SimpleReport getSimpleReport(Long reportId) {
        return simpleReportRepository.findById(reportId).orElseThrow(() -> new SimpleReportNotFoundException("요약결과보고서를 찾을 수 없습니다."));
    }
}
