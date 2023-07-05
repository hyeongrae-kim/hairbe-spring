package com.example.hairbackend.presentation.face.request;

import com.example.hairbackend.domain.face.entity.JawShapeType;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
public class UserFaceFeatureRequest {
    private MultipartFile file;
    private String username;
    private boolean cheekbone;
}
