package com.example.hairbackend.domain.face.service;

import com.example.hairbackend.application.FastApiRequestService;
import com.example.hairbackend.application.face.dto.FaceImageAnalysisDto;
import com.example.hairbackend.domain.face.entity.*;
import com.example.hairbackend.domain.face.repository.FaceAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

public interface FaceAnalysisService {
    FaceAnalysis analysisFace(MultipartFile imageFile, String username, Boolean cheekboon, JawShapeType jawShape) throws Exception;
    FaceAnalysis getAnalysisFace(Long faceAnalysisId);
}