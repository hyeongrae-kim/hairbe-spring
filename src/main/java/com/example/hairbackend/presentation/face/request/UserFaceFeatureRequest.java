package com.example.hairbackend.presentation.face.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@NoArgsConstructor
public class UserFaceFeatureRequest {
    private MultipartFile file;
    private String username;
    private boolean cheekbone;
}
