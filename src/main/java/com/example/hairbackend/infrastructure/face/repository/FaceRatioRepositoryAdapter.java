package com.example.hairbackend.infrastructure.face.repository;

import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.face.repository.FaceRatioRepository;
import com.example.hairbackend.domain.report.entity.FaceRatioReport;
import com.example.hairbackend.infrastructure.report.repository.Ratio.JpaFaceRatioReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FaceRatioRepositoryAdapter implements FaceRatioRepository{

    private final JpaFaceRatioRepository jpaFaceRatioRepository;

    @Override
    public FaceRatio save(FaceRatio faceRatio) {
        return jpaFaceRatioRepository.save(faceRatio);
    }
}
