package com.example.hairbackend.application.editor;

import com.example.hairbackend.domain.editor.service.EditorImageValidateService;
import com.example.hairbackend.infrastructure.FastApiRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class EditorImageValidateServiceImpl implements EditorImageValidateService {
    private final FastApiRequestService fastApiFaceValidateService;
    @Override
    public String validateImage(MultipartFile imageFile){
        return fastApiFaceValidateService.validateFaceImage(imageFile);
    }
}
