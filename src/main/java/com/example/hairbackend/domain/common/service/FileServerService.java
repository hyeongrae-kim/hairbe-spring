package com.example.hairbackend.domain.common.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileServerService {
    String uploadFile(MultipartFile multipartFile, String name) throws IOException;
    String getFileUrl(String name);
    MultipartFile downloadFile(String serverFileName) throws IOException;
}
