package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.common.exception.PartReportNotFoundException;
import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.DetailReport;
import com.example.hairbackend.domain.report.entity.PartReport;
import com.example.hairbackend.domain.report.repository.DetailReportRepository;
import com.example.hairbackend.domain.report.repository.PartReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DetailReportRepositoryAdapter implements DetailReportRepository {
    private final JpaDetailReportRepository jpaDetailReportRepository;

    @Override
    public DetailReport save(DetailReport detailReport) {
        return jpaDetailReportRepository.save(detailReport);
    }

    @Override
    public List<DetailReport> findByUserName(String username) {
        return jpaDetailReportRepository.findByUserName(username);
    }
}