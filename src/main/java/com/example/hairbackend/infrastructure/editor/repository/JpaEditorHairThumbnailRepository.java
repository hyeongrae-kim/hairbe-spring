package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.Gender;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaEditorHairThumbnailRepository extends JpaRepository<EditorHairThumbnail, Long> {
    List<EditorHairThumbnail> findByGenderAndActive(Gender gender, Boolean active);
    List<EditorHairThumbnail> findByGender(Gender gender);
    EditorHairThumbnail findByName(String name);
}
