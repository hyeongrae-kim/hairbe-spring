package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.repository.PartReportRepository;
import com.example.hairbackend.domain.report.service.PartReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PartReportServiceImpl implements PartReportService {
    private final PartReportRepository partReportRepository;
    @Override
    public FaceShapeReport getPartReport(FaceLengthType faceLengthType, FaceShapeType faceShapeType) {
        return partReportRepository.findByFaceRatioTypeAndFaceShapeType(faceLengthType,faceShapeType);
    }
}
