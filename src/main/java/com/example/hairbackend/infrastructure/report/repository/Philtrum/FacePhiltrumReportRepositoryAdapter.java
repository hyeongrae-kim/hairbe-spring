package com.example.hairbackend.infrastructure.report.repository.Philtrum;

import com.example.hairbackend.domain.face.entity.Enum.FacePhiltrumType;
import com.example.hairbackend.domain.report.entity.FacePhiltrumReport;
import com.example.hairbackend.domain.report.repository.FacePhiltrumReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FacePhiltrumReportRepositoryAdapter implements FacePhiltrumReportRepository {

    private final JpaFacePhiltrumReportRepository jpaFacePhiltrumReportRepository;
    @Override
    public FacePhiltrumReport getFacePhiltrumReportById(Long facePhiltrumReportId) {
        return jpaFacePhiltrumReportRepository.findById(facePhiltrumReportId).get();
    }

    @Override
    public FacePhiltrumReport getFacePhiltrumReportByType(FacePhiltrumType facePhiltrumType) {
        return jpaFacePhiltrumReportRepository.findFacePhiltrumReportByFacePhiltrumType(facePhiltrumType);
    }
}
