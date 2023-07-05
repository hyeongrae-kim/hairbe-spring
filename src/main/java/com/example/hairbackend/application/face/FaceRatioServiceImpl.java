package com.example.hairbackend.application.face;

import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.face.repository.FaceRatioRepository;
import com.example.hairbackend.domain.face.service.FaceRatioService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FaceRatioServiceImpl implements FaceRatioService {
    private final FaceRatioRepository faceRatioRepository;
    private final UserRepository userRepository;

    @Override
    public FaceRatio createFaceRatio(FaceRatio faceRatio) {
        FaceRatio save_faceRatio = faceRatioRepository.save(faceRatio);
        return save_faceRatio;
    }
}
