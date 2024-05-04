package com.example.hairbackend.domain.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.Gender;

import java.util.List;

public interface EditorHairThumbnailRepository {
    List<EditorHairThumbnail> findByGenderAndActive(Gender gender, Boolean active);
    List<EditorHairThumbnail> findByGender(Gender gender);
    EditorHairThumbnail findById(Long id);
    List<EditorHairThumbnail> findAllById(List<Long> ids);
    List<EditorHairThumbnail> findAllByNames(List<String> names);
    EditorHairThumbnail findByName(String name);
}
