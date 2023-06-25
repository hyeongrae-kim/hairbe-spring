package com.example.hairbackend.domain.face.service;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.user.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FaceImageService{
    void createFaceImage(MultipartFile multipartFile, User user) throws IOException;
    FaceImage getFaceImageFile(String userId) throws Exception;
    boolean existsFaceImageByUserName(String username);
    boolean existsFaceImageByImageName(String imageName);
    void duplicatedImageName(String imageName);
}
