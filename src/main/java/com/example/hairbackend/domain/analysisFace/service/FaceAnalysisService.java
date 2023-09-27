package com.example.hairbackend.domain.analysisFace.service;

import com.example.hairbackend.domain.analysisFace.entity.*;
import com.example.hairbackend.domain.analysisFace.entity.Enum.JawShapeType;
import com.example.hairbackend.application.analysisFace.dto.FaceImageAnalysisDto;
import org.springframework.web.multipart.MultipartFile;

public interface FaceAnalysisService {
    FaceAnalysis analysisFace(MultipartFile imageFile, String username, Boolean cheekboon, JawShapeType jawShape) throws Exception;
    FaceImageAnalysisDto getAnalysisFace(Long faceAnalysisId) throws Exception;
}