package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.EditorRequestResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaEditorRequestResultRepository extends JpaRepository<EditorRequestResult, Long> {
}
