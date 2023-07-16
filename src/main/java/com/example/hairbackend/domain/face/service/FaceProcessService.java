package com.example.hairbackend.domain.face.service;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.application.report.dto.ProcessedFaceValue;

public interface FaceProcessService {
    public ProcessedFaceValue processFaceValue(FaceAnalysis faceAnalysis);
}
