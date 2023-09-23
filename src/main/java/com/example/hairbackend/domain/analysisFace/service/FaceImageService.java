package com.example.hairbackend.domain.analysisFace.service;

import com.example.hairbackend.domain.analysisFace.entity.FaceImage;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FaceImageService{
    FaceImage createFaceImage(MultipartFile multipartFile,String imgByteArray, String username) throws IOException;
    String getFaceImageFile(String imgFileName) throws Exception;
    boolean existsFaceImageByImageName(String imageName);
    void duplicatedImageName(String imageName);
}
