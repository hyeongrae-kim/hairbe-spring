package com.example.hairbackend.application.editor.dto;

import com.example.hairbackend.domain.editor.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.EditorRequest;
import com.example.hairbackend.domain.editor.EditorRequestResult;
import com.example.hairbackend.domain.editor.Gender;
import com.example.hairbackend.domain.user.entity.Language;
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

    public static List<EditorRequestResultDto> fromEntity(EditorRequest editorRequest){
        List<EditorRequestResult> editorRequestResults = editorRequest.getResults();
        return editorRequestResults.stream().map(editorRequestResult -> EditorRequestResultDto.builder()
                        .displayName(editorRequestResult.getDisplayName())
                        .colorDisplayName(editorRequestResult.getColorDisplayName())
                        .lengthDisplayName(editorRequestResult.getLengthDisplayName())
                        .styleDisplayName(editorRequestResult.getStyleDisplayName())
                        .imgUrl(editorRequestResult.getImgUrl()).build())
                .collect(Collectors.toList());
    }

    public EditorRequestResultDto setImageUrl(String imageUrl){
        this.imgUrl = imageUrl;
        return this;
    }
}
