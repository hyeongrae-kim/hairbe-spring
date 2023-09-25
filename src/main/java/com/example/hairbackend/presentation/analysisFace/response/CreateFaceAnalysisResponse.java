package com.example.hairbackend.presentation.analysisFace.response;

import lombok.Builder;
import lombok.Getter;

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
