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
        // 사용자 얼굴 분석 정보 활용해서 결과보고서 생성 및 저장, 반환
        User user = userRepository.findByName(username);
        FaceAnalysis faceAnalysis = faceAnalysisRepository.findById(analysisFaceId);

        FaceShapeReport faceShapeReport = partReportRepository.findByFaceRatioTypeAndFaceShapeType(faceAnalysis.getFaceFeature().getFaceLengthType(),faceAnalysis.getFaceFeature().getFaceShapeType());
        return detailReportRepository.save(DetailReport.builder()
                        .faceShapeReport(faceShapeReport)
                        .faceAnalysis(faceAnalysis)
                        .user(user)
                        .build());
    }

    @Override
    public List<DetailReport> getDetailReportList(String username) {
        // 사용자 정보로 생성되었던 결과보고서 조회 및 반환
        return detailReportRepository.findByUserName(username);
    }
}
