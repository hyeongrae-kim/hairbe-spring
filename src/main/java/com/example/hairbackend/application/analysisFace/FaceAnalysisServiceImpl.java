package com.example.hairbackend.application.analysisFace;

import com.example.hairbackend.infrastructure.FastApiRequestService;
import com.example.hairbackend.application.analysisFace.dto.FaceImageAnalysisApiRequest;
import com.example.hairbackend.application.analysisFace.dto.FaceImageAnalysisDto;
import com.example.hairbackend.domain.analysisFace.entity.*;
import com.example.hairbackend.domain.analysisFace.entity.Enum.JawShapeType;
import com.example.hairbackend.domain.analysisFace.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.analysisFace.service.FaceAnalysisService;
import com.example.hairbackend.domain.analysisFace.service.FaceImageService;
import com.example.hairbackend.domain.analysisFace.service.FacePointService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional
@RequiredArgsConstructor
public class FaceAnalysisServiceImpl implements FaceAnalysisService {
    private final FastApiRequestService fastApiRequestService;
    private final FaceImageService faceImageService;
    private final FacePointService facePointService;
    private final FaceAnalysisRepository faceAnalysisRepository;
    private final UserService userService;

    public FaceAnalysis analysisFace(MultipartFile imageFile, String username, Boolean cheekboon, JawShapeType jawShape) throws Exception {
        User user = userService.getUserByName(username);

        //얼굴 분석
        FaceImageAnalysisApiRequest faceImageAnalysisApiRequest = fastApiRequestService.requestFaceImageAnalysis(imageFile);

        //결과 저장
        FacePoint facePoint = facePointService.createFacePoint(faceImageAnalysisApiRequest.getFacePoint().toEntity());

        FaceImage faceImage = faceImageService.createFaceImage(imageFile, faceImageAnalysisApiRequest.getImage(), username);

        FaceRatio faceRatio = faceImageAnalysisApiRequest.getFaceRatio().toEntity();
        FaceFeature faceFeature = faceImageAnalysisApiRequest.getFaceFeature().toEntity();
        faceFeature.updateJawAndCheekbone(jawShape,cheekboon);

        FaceAnalysis faceAnalysis = FaceAnalysis.builder()
                .faceImage(faceImage)
                .faceRatio(faceRatio)
                .faceFeature(faceFeature)
                .facePoint(facePoint)
                .user(user)
                .build();
        return faceAnalysisRepository.save(faceAnalysis);
    }

    @Override
    @Transactional(readOnly = true)
    public FaceImageAnalysisDto getAnalysisFace(Long faceAnalysisId) throws Exception {
        FaceAnalysis faceAnalysis = faceAnalysisRepository.findById(faceAnalysisId);
        String filePath = faceImageService.getFaceImageFile(faceAnalysis.getFaceImage().getCropFilename());
        return FaceImageAnalysisDto.of(faceAnalysis,filePath);
    }
}
