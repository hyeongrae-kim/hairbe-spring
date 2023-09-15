package com.example.hairbackend.application.face;

import com.example.hairbackend.common.CustomMultipartFile;
import com.example.hairbackend.domain.common.exception.DuplicateUserNameException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.repository.FaceImageRepository;
import com.example.hairbackend.domain.face.service.FaceImageService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.Base64;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FaceImageServiceImpl implements FaceImageService {
    private final FileServerService fileServerService;
    private final FaceImageRepository faceImageRepository;
    private final UserRepository userRepository;

    @Value("${cloud.aws.s3.bucket}")
    private String bucket;

    @Value("${cloud.aws.s3.env.path}")
    private String facePath;

    @Override
    @Transactional
    public FaceImage createFaceImage(MultipartFile imageFile, String base64Image, String username) throws IOException {
        User user = userRepository.findByName(username);
        String fileName = UUID.randomUUID() + imageFile.getOriginalFilename();
        String cropFileName = "CROP_" + fileName;

        FaceImage faceImage = FaceImage.builder()
                .serverFilename(fileName)
                .cropFilename(cropFileName)
                .originalFilename(imageFile.getOriginalFilename())
                .user(user)
                .build();

        FaceImage save_faceImage = faceImageRepository.save(faceImage);

        MultipartFile cropImageFile = convertBase64ImageToMultipartFile(base64Image,cropFileName);

        fileServerService.uploadFile(bucket, imageFile, fileName);
        fileServerService.uploadFile(bucket, cropImageFile, cropFileName);
        return save_faceImage;
    }

    @Override
    public String getFaceImageFile(String imgFileName) throws Exception {
        return fileServerService.getPresignedUrl(bucket, facePath, imgFileName);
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
    @Transactional(readOnly = true)
    public void duplicatedImageName(String imageName) {
        if(existsFaceImageByImageName(imageName)) {
            throw new DuplicateUserNameException("이미 존재하는 파일명입니다.");
        }
    }

    public MultipartFile convertBase64ImageToMultipartFile(String base64Image, String fileName) throws IOException {
        byte[] imageBytes = Base64.getDecoder().decode(base64Image);
        File tempFile = File.createTempFile("crop_temp", ".jpg");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(imageBytes);
        }
        return new CustomMultipartFile(tempFile, fileName, "image/jpeg");
    }
}
