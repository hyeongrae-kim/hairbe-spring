package com.example.hairbackend.domain.face.service;

import com.example.hairbackend.domain.face.entity.FacePoint;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FacePointService {
    FacePoint createFacePoint(FacePoint facePoint);
}
