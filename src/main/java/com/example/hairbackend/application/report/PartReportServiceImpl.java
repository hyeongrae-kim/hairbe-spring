package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.PartReport;
import com.example.hairbackend.domain.report.repository.PartReportRepository;
import com.example.hairbackend.domain.report.service.PartReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PartReportServiceImpl implements PartReportService {
    private final PartReportRepository partReportRepository;
    @Override
    public PartReport getPartReport(FaceRatioType faceRatioType, FaceShapeType faceShapeType) {
        return partReportRepository.findByFaceRatioTypeAndFaceShapeType(faceRatioType,faceShapeType);
    }
}
