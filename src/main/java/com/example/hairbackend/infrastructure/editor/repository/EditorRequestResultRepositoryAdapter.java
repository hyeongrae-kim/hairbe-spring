package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorRequestResult;
import com.example.hairbackend.domain.editor.repository.EditorRequestResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EditorRequestResultRepositoryAdapter implements EditorRequestResultRepository {
    private final JpaEditorRequestResultRepository jpaEditorRequestResultRepository;

    @Override
    public EditorRequestResult save(EditorRequestResult editorRequestResult) {
        return jpaEditorRequestResultRepository.save(editorRequestResult);
    }

    @Override
    public List<EditorRequestResult> findByEditorRequestId(Long editorRequestId) {
        return jpaEditorRequestResultRepository.findByEditorRequestId(editorRequestId);
    }

    @Override
    public void deleteById(Long id) {
        jpaEditorRequestResultRepository.deleteById(id);
    }
}
