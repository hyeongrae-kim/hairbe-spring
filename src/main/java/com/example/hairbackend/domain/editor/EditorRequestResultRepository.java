package com.example.hairbackend.domain.editor;

import java.util.List;

public interface EditorRequestResultRepository {
    EditorRequestResult save(EditorRequestResult editorRequestResult);

    List<EditorRequestResult> findByEditorRequestId(Long editorRequestId);
    void deleteById(Long id);
}
