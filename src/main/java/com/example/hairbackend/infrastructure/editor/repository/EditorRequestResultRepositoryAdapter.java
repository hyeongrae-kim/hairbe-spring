package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.EditorRequestResult;
import com.example.hairbackend.domain.editor.EditorRequestResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EditorRequestResultRepositoryAdapter implements EditorRequestResultRepository {
    private final JpaEditorRequestResultRepository jpaEditorRequestResultRepository;
    @Override
    public EditorRequestResult save(EditorRequestResult editorRequestResult) {
        return jpaEditorRequestResultRepository.save(editorRequestResult);
    }
}
