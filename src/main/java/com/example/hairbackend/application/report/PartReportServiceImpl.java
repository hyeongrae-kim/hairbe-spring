package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.repository.FaceShapeReportRepository;
import com.example.hairbackend.domain.report.service.PartReportService;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PartReportServiceImpl implements PartReportService {
    private final FaceShapeReportRepository faceShapeReportRepository;
    @Override
    public FaceShapeReport getPartReport(FaceLengthType faceLengthType, FaceShapeType faceShapeType, Language language) {
        return faceShapeReportRepository.findByType(faceShapeType, faceLengthType, language);
    }
}
