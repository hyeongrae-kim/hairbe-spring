package com.example.hairbackend.application.editor.dto;

import com.example.hairbackend.domain.editor.EditorRequest;
import com.example.hairbackend.domain.editor.EditorRequestResult;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Builder
public class EditorRequestResultDto {
    private String displayName;
    private String colorDisplayName;
    private String lengthDisplayName;
    private String bangsDisplayName;
    private String styleDisplayName;
    private String imgUrl;

    public static EditorRequestResultDto fromEntity(EditorRequestResult editorRequestResult, String presignedImageUrl){
        return EditorRequestResultDto.builder()
                .displayName(editorRequestResult.getDisplayName())
                .colorDisplayName(editorRequestResult.getColorDisplayName())
                .lengthDisplayName(editorRequestResult.getLengthDisplayName())
                .bangsDisplayName(editorRequestResult.getBangsDisplayName())
                .styleDisplayName(editorRequestResult.getStyleDisplayName())
                .imgUrl(presignedImageUrl)
                .build();
    }
}
