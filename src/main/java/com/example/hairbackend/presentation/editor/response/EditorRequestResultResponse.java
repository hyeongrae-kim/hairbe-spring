package com.example.hairbackend.presentation.editor.response;

import com.example.hairbackend.application.editor.dto.EditorRequestResultDto;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class EditorRequestResultResponse {
    private String originImageUrl;
    private int imageWidth;
    private int imageHeight;
    private Boolean freeGeneration;
    private List<EditorRequestResultDto> editorRequestResultDtoList;

    public static EditorRequestResultResponse create(String originImageUrl, int imageWidth, int imageHeight, Boolean freeGeneration, List<EditorRequestResultDto> editorRequestResultDtoList){
        return EditorRequestResultResponse.builder()
                .originImageUrl(originImageUrl)
                .imageWidth(imageWidth)
                .imageHeight(imageHeight)
                .freeGeneration(freeGeneration)
                .editorRequestResultDtoList(editorRequestResultDtoList)
                .build();
    }
}
