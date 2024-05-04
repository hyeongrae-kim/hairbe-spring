package com.example.hairbackend.domain.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorRequestResult;

import java.util.List;

public interface EditorRequestResultRepository {
    EditorRequestResult save(EditorRequestResult editorRequestResult);

    List<EditorRequestResult> findByEditorRequestId(Long editorRequestId);
    void deleteById(Long id);
}
