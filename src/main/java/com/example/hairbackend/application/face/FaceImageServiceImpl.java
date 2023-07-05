package com.example.hairbackend.application.face;

import com.example.hairbackend.domain.common.exception.DuplicateUserNameException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.repository.FaceImageRepository;
import com.example.hairbackend.domain.face.service.FaceImageService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FaceImageServiceImpl implements FaceImageService {
    private final FileServerService fileServerService;
    private final FaceImageRepository faceImageRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public FaceImage createFaceImage(MultipartFile multipartFile, String username) throws IOException {
        User user = userRepository.findByName(username);
        String fileName = UUID.randomUUID() + multipartFile.getOriginalFilename();

        FaceImage faceImage = FaceImage.builder()
                .serverFilename(fileName)
                .originalFilename(multipartFile.getOriginalFilename())
                .user(user)
                .build();

        FaceImage save_faceImage = faceImageRepository.save(faceImage);
        fileServerService.uploadFile(multipartFile, fileName);
        return save_faceImage;
    }

    @Override
    public FaceImage getFaceImageFile(String username) throws Exception {
        FaceImage faceImage = faceImageRepository.findByUserName(username);

        return faceImage;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsFaceImageByUserName(String username){
        return faceImageRepository.existsByUserName(username);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsFaceImageByImageName(String imageName){
        return faceImageRepository.existsByUserName(imageName);
    }

    @Override
    public void duplicatedImageName(String imageName) {
        if(existsFaceImageByImageName(imageName)) {
            throw new DuplicateUserNameException("이미 존재하는 파일명입니다.");
        }
    }
}
