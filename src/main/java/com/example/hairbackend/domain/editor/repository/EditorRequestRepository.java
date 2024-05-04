package com.example.hairbackend.domain.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorRequest;

import java.util.List;

public interface EditorRequestRepository {
    EditorRequest save(EditorRequest editorRequest);
    EditorRequest findByImageName(String imageName);
    List<EditorRequest> findByUserIdOrderByCreatedDateDesc(Long userId);
    void deleteById(Long id);
}
