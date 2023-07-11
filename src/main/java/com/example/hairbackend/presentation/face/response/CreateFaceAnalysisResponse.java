package com.example.hairbackend.presentation.face.response;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
public class CreateFaceAnalysisResponse {
    private Long id;

    public static CreateFaceAnalysisResponse from(Long id){
        return CreateFaceAnalysisResponse.builder()
                .id(id)
                .build();
    }
}
