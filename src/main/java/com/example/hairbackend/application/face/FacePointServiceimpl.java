package com.example.hairbackend.application.face;

import com.example.hairbackend.domain.face.entity.FacePoint;
import com.example.hairbackend.domain.face.repository.FacePointRepository;
import com.example.hairbackend.domain.face.service.FacePointService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FacePointServiceimpl implements FacePointService {
    private final FacePointRepository facePointRepository;

    @Override
    public FacePoint createFacePoint(FacePoint facePoint) {
        return facePointRepository.save(facePoint);
    }
}
