package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorRequestResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaEditorRequestResultRepository extends JpaRepository<EditorRequestResult, Long> {
    List<EditorRequestResult> findByEditorRequestId(Long editorRequestId);
}
