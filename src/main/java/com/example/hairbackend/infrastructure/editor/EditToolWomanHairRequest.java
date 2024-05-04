package com.example.hairbackend.infrastructure.editor;

import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@Data
public class EditToolWomanHairRequest {
    private int hairstyle_id;
    private String hairstyle_name;
    private List<EditToolHairRequestAttribute> hairstyle_attributes;
    private String result_image_path;

    public static EditToolWomanHairRequest create(EditorHairThumbnail thumbnail, String resultImgPath){
        return EditToolWomanHairRequest.builder()
                .hairstyle_id(thumbnail.getId().intValue())
                .hairstyle_name(thumbnail.getName())
                .hairstyle_attributes(EditToolHairRequestAttribute.createList(thumbnail))
                .result_image_path(resultImgPath)
                .build();
    }
}
