package com.example.hairbackend.presentation.editer;

import lombok.Builder;
import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Builder
@Getter
public class HairEditToolRequest {
    private final MultipartFile originalImg;
    private final MultipartFile maskImg;
    private final MultipartFile cannyImg;
}
