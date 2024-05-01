package com.example.hairbackend.application.editor.dto;

import com.example.hairbackend.domain.editor.EditorRequest;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Builder
public class EditorRequestDto {
    private Boolean complete;
    private Boolean freeGeneration;
    private String imageName;
    private int imageWidth;
    private int imageHeight;
    private String originalImageUrl;
    private String startTime;
    private List<EditorRequestResultDto> editorRequestResultList;

    public static EditorRequestDto fromEntity(EditorRequest editorRequest, List<EditorRequestResultDto> editorRequestResultDtoList, String originalImageUrl) {
        return EditorRequestDto.builder()
                .complete(editorRequest.getComplete())
                .freeGeneration(editorRequest.getFreeGeneration())
                .imageName(editorRequest.getImageName())
                .imageWidth(editorRequest.getImageWidth())
                .imageHeight(editorRequest.getImageHeight())
                .originalImageUrl(originalImageUrl)
                .startTime(editorRequest.getCreatedDate().toString())
                .editorRequestResultList(editorRequestResultDtoList)
                .build();
    }
}