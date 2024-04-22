package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.EditorHairThumbnailRepository;
import com.example.hairbackend.domain.editor.Gender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EditorHairThumbnailRepositoryAdapter implements EditorHairThumbnailRepository {
    private final JpaEditorHairThumbnailRepository jpaEditorHairThumbnailRepository;

    @Override
    public List<EditorHairThumbnail> findByGenderAndActive(Gender gender, Boolean active) {
        return jpaEditorHairThumbnailRepository.findByGenderAndActive(gender, active);
    }
}
