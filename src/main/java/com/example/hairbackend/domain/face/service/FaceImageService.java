package com.example.hairbackend.domain.face.service;

import com.example.hairbackend.domain.face.entity.FaceFeature;
import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.entity.FacePoint;
import com.example.hairbackend.domain.user.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FaceImageService{
    FaceImage createFaceImage(MultipartFile multipartFile,String imgByteArray, String username) throws IOException;
    String getFaceImageFile(String imgFileName) throws Exception;
    boolean existsFaceImageByUserName(String username);
    boolean existsFaceImageByImageName(String imageName);
    void duplicatedImageName(String imageName);
}
