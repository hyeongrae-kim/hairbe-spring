package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaEditorRequestRepository extends JpaRepository<EditorRequest, Long> {
    EditorRequest findByImageName(String imageName);
    List<EditorRequest> findByUserIdOrderByCreatedDateDesc(Long userId);
}
