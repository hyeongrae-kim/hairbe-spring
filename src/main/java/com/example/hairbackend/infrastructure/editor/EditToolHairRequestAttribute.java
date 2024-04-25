package com.example.hairbackend.infrastructure.editor;

import com.example.hairbackend.domain.editor.EditorHairThumbnail;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@Builder
public class EditToolHairRequestAttribute {
    private String name;
    private String category;

    public static List<EditToolHairRequestAttribute> createList(EditorHairThumbnail thumbnail){
        return Stream.of(
                thumbnail.getEditorHairStyleColor() != null ? create(thumbnail.getEditorHairStyleColor().getName(), "color") : null,
                thumbnail.getEditorHairStyleBangs() != null ? create(thumbnail.getEditorHairStyleBangs().getName(), "bangs") : null,
                thumbnail.getEditorHairStyleLength() != null ? create(thumbnail.getEditorHairStyleLength().getName(), "length") : null,
                thumbnail.getEditorHairStyleCategory() != null ? create(thumbnail.getEditorHairStyleCategory().getName(), "style") : null
        ).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public static EditToolHairRequestAttribute create(String name, String category){
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        return EditToolHairRequestAttribute.builder()
                .name(name)
                .category(category)
                .build();
    }
}
