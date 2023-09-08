package com.example.hairbackend.presentation.editer;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Getter
@NoArgsConstructor
public class HairEditToolRequest {
    String imgName;
    String userName;
    String token;
}
