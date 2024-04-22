package com.example.hairbackend.domain.editor;

import java.util.List;

public interface EditorHairThumbnailRepository {
    List<EditorHairThumbnail> findByGenderAndActive(Gender gender, Boolean active);
}
