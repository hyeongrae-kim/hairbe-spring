package com.example.hairbackend.presentation.editor.response;

import com.example.hairbackend.application.editor.dto.EditorRequestResultDto;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class EditorRequestResultResponse {
    private String originImageUrl;
    private List<EditorRequestResultDto> editorRequestResultDtoList;

    public static EditorRequestResultResponse create(List<EditorRequestResultDto> editorRequestResultDtoList, String originImageUrl){
        return EditorRequestResultResponse.builder()
                .originImageUrl(originImageUrl)
                .editorRequestResultDtoList(editorRequestResultDtoList)
                .build();
    }
}
