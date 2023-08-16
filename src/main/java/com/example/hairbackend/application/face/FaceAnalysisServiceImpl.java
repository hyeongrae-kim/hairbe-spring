package com.example.hairbackend.application.face;

import com.example.hairbackend.infrastructure.FastApiRequestService;
import com.example.hairbackend.application.face.dto.FaceImageAnalysisApiRequest;
import com.example.hairbackend.application.face.dto.FaceImageAnalysisDto;
import com.example.hairbackend.domain.face.entity.*;
import com.example.hairbackend.domain.face.entity.Enum.JawShapeType;
import com.example.hairbackend.domain.face.repository.FaceAnalysisRepository;
import com.example.hairbackend.domain.face.service.FaceAnalysisService;
import com.example.hairbackend.domain.face.service.FaceImageService;
import com.example.hairbackend.domain.face.service.FacePointService;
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
//    private final FaceRatioService faceRatioService;
    private final FaceImageService faceImageService;
    private final FacePointService facePointService;
//    private final FaceFeatureRepository faceFeatureRepository;
    private final FaceAnalysisRepository faceAnalysisRepository;
    private final UserService userService;

    public FaceAnalysis analysisFace(MultipartFile imageFile, String username, Boolean cheekboon, JawShapeType jawShape) throws Exception {
        User user = userService.getUserByName(username);

        //얼굴 분석
        FaceImageAnalysisApiRequest faceImageAnalysisApiRequest = fastApiRequestService.requestFaceImageAnalysis(imageFile);

        //결과 저장
//        FaceRatio faceRatio = faceRatioService.createFaceRatio(faceImageAnalysisApiRequest.getFaceRatio().toEntity());
        FacePoint facePoint = facePointService.createFacePoint(faceImageAnalysisApiRequest.getFacePoint().toEntity());

//        FacePoint facePoint = faceImageAnalysisApiRequest.getFacePoint().toEntity();

        FaceImage faceImage = faceImageService.createFaceImage(imageFile, faceImageAnalysisApiRequest.getImage(), username);

        FaceRatio faceRatio = faceImageAnalysisApiRequest.getFaceRatio().toEntity();
        FaceFeature faceFeature = faceImageAnalysisApiRequest.getFaceFeature().toEntity();
        faceFeature.updateJawAndCheekbone(jawShape,cheekboon);

//        FaceFeature s_faceFeature = faceFeatureRepository.save(faceFeature);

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
