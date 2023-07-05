package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.report.entity.DetailReport;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.repository.DetailReportRepository;
import com.example.hairbackend.domain.report.repository.PartReportRepository;
import com.example.hairbackend.domain.report.service.DetailReportService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetailReportServiceImpl implements DetailReportService {
    private final DetailReportRepository detailReportRepository;
    private final FaceAnalysisRepository faceAnalysisRepository;
    private final PartReportRepository partReportRepository;
    private final UserRepository userRepository;

    @Override
    public DetailReport create(String username,Long analysisFaceId) {
        User user = userRepository.findByName(username);
        FaceAnalysis faceAnalysis = faceAnalysisRepository.findById(analysisFaceId);

        FaceShapeReport faceShapeReport = partReportRepository.findByFaceRatioTypeAndFaceShapeType(faceAnalysis.getFaceFeature().getFaceRatioType(),faceAnalysis.getFaceFeature().getFaceShapeType());
        return detailReportRepository.save(DetailReport.builder()
                        .faceShapeReport(faceShapeReport)
                        .faceAnalysis(faceAnalysis)
                        .user(user)
                        .build());
    }

    @Override
    public List<DetailReport> getDetailReportList(String username) {
        return detailReportRepository.findByUserName(username);
    }
}
