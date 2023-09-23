package com.example.hairbackend.domain.common.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileServerService {
    String uploadFile(String bucket, MultipartFile multipartFile, String name) throws IOException;

    String uploadPresignedUrl(String bucket, String name);
    String getPresignedUrl(String bucket, String path, String name);
    String getPresignedUrl(String bucket, String path);
    MultipartFile downloadFile(String bucket, String serverFileName) throws IOException;
    boolean fileExists(String bucket, String path, String s3FileName);
    boolean fileExists(String bucket, String path);
    boolean isFileExists(String bucket, String path);
}
