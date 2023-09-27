package com.example.hairbackend.application.analysisFace;

import com.example.hairbackend.domain.analysisFace.entity.FacePoint;
import com.example.hairbackend.domain.analysisFace.repository.FacePointRepository;
import com.example.hairbackend.domain.analysisFace.service.FacePointService;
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
