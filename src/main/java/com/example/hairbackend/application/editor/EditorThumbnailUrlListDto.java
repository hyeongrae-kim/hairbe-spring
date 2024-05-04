package com.example.hairbackend.application.editor;

import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class EditorThumbnailUrlListDto {
    private String thumbnailPath;
    private String thumbnailName;
    private String thumbnailDisplayName;
    private String hairStyleBangsDisplayName;
    private String hairStyleLengthDisplayName;
    private String hairStyleColorDisplayName;
    private String hairStyleCategoryDisplayName;
    private Boolean active;
    private List<String> hairStyleSubCategoryDisplayName;

    public static EditorThumbnailUrlListDto fromEntity(EditorHairThumbnail editorHairThumbnail, String thumbnailPath, Language language) {
        return EditorThumbnailUrlListDto.builder()
                .thumbnailPath(thumbnailPath)
                .thumbnailName(editorHairThumbnail.getName())
                .thumbnailDisplayName(language == Language.KO ? editorHairThumbnail.getDisplayNameKo() : editorHairThumbnail.getDisplayNameEn())
                .hairStyleBangsDisplayName(language == Language.KO ? editorHairThumbnail.getEditorHairStyleBangs().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleBangs().getDisplayNameEn())
                .hairStyleLengthDisplayName(language == Language.KO ? editorHairThumbnail.getEditorHairStyleLength().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleLength().getDisplayNameEn())
                .hairStyleColorDisplayName(language == Language.KO ? editorHairThumbnail.getEditorHairStyleColor().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleColor().getDisplayNameEn())
                .hairStyleCategoryDisplayName(language == Language.KO ? editorHairThumbnail.getEditorHairStyleCategory().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleCategory().getDisplayNameEn())
                .active(editorHairThumbnail.getActive())
                .hairStyleSubCategoryDisplayName(null).build();
    }
}
