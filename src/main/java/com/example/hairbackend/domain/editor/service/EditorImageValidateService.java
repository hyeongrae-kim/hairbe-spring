package com.example.hairbackend.domain.editor.service;

import org.springframework.web.multipart.MultipartFile;

public interface EditorImageValidateService {
    String validateImage(MultipartFile imageFile);
}
