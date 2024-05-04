package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.common.exception.EditorThumbnailNotFoundException;
import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.repository.EditorHairThumbnailRepository;
import com.example.hairbackend.domain.editor.Gender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EditorHairThumbnailRepositoryAdapter implements EditorHairThumbnailRepository {
    private final JpaEditorHairThumbnailRepository jpaEditorHairThumbnailRepository;

    @Override
    public List<EditorHairThumbnail> findByGenderAndActive(Gender gender, Boolean active) {
        return jpaEditorHairThumbnailRepository.findByGenderAndActive(gender, active);
    }

    @Override
    public List<EditorHairThumbnail> findByGender(Gender gender) {
        return jpaEditorHairThumbnailRepository.findByGender(gender);
    }

    @Override
    public EditorHairThumbnail findById(Long id) {
        return jpaEditorHairThumbnailRepository.findById(id).orElseThrow(() -> new EditorThumbnailNotFoundException("저장되지 않은 스타일입니다."));
    }

    @Override
    public List<EditorHairThumbnail> findAllById(List<Long> ids) {
        return jpaEditorHairThumbnailRepository.findAllById(ids);
    }

    @Override
    public List<EditorHairThumbnail> findAllByNames(List<String> names) {
        return names.stream().map(jpaEditorHairThumbnailRepository::findByName).collect(Collectors.toList());
    }

    @Override
    public EditorHairThumbnail findByName(String name) {
        return jpaEditorHairThumbnailRepository.findByName(name);
    }
}
