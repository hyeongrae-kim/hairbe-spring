package com.example.hairbackend.domain.face.service;

import com.example.hairbackend.domain.face.entity.*;
import com.example.hairbackend.domain.face.entity.Enum.JawShapeType;
import com.example.hairbackend.application.face.dto.FaceImageAnalysisDto;
import org.springframework.web.multipart.MultipartFile;

public interface FaceAnalysisService {
    FaceAnalysis analysisFace(MultipartFile imageFile, String username, Boolean cheekboon, JawShapeType jawShape) throws Exception;
    FaceImageAnalysisDto getAnalysisFace(Long faceAnalysisId) throws Exception;
}