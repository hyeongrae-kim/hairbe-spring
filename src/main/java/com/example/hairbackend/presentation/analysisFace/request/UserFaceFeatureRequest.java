package com.example.hairbackend.presentation.analysisFace.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@NoArgsConstructor
public class UserFaceFeatureRequest {
    private MultipartFile file;
    private String username;
    private boolean cheekbone;
}
