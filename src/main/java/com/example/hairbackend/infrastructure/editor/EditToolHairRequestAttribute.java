package com.example.hairbackend.infrastructure.editor;

import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@Data
@Builder
public class EditToolHairRequestAttribute {
    private String name;
    private String category;

    public static List<EditToolHairRequestAttribute> createList(EditorHairThumbnail thumbnail){
        return Stream.of(
                thumbnail.getEditorHairStyleColor().getDisplayNameKo() != null ? create(thumbnail.getEditorHairStyleColor().getName(), "color") : null,
                thumbnail.getEditorHairStyleBangs().getDisplayNameKo() != null ? create(thumbnail.getEditorHairStyleBangs().getName(), "bangs") : null,
                thumbnail.getEditorHairStyleLength().getDisplayNameKo() != null ? create(thumbnail.getEditorHairStyleLength().getName(), "length") : null,
                thumbnail.getEditorHairStyleCategory().getDisplayNameKo() != null ? create(thumbnail.getEditorHairStyleCategory().getName(), "style") : null
        ).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public static EditToolHairRequestAttribute create(String name, String category){
        return EditToolHairRequestAttribute.builder()
                .name(name)
                .category(category)
                .build();
    }
}
