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
    private String startTime;

    public static List<EditorRequestDto> fromEntity(List<EditorRequest> editorRequests) {
        return editorRequests.stream().map(editorRequest -> EditorRequestDto.builder()
                        .complete(editorRequest.getComplete())
                        .freeGeneration(editorRequest.getFreeGeneration())
                        .imageName(editorRequest.getImageName())
                        .startTime(editorRequest.getCreatedDate().toString())
                        .build())
                .collect(Collectors.toList());
    }
}