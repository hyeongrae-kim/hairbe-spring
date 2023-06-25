package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.SimpleReport;
import com.example.hairbackend.domain.report.repository.SimpleReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SimpleReportRepositoryAdapter implements SimpleReportRepository {
    private final JpaSimpleReportRepository jpaSimpleReportRepository;

    @Override
    public Optional<SimpleReport> findById(Long reportId) {
        return jpaSimpleReportRepository.findById(reportId);
    }
}
