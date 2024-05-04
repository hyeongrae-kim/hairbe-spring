package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.entity.EditorRequest;
import com.example.hairbackend.domain.editor.repository.EditorRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EditorRequestRepositoryAdapter implements EditorRequestRepository {
    private final JpaEditorRequestRepository jpaEditorRequestRepository;

    @Override
    public EditorRequest save(EditorRequest editorRequest) {
        return jpaEditorRequestRepository.save(editorRequest);
    }

    @Override
    public EditorRequest findByImageName(String imageName) {
       return jpaEditorRequestRepository.findByImageName(imageName);
    }

    @Override
    public List<EditorRequest> findByUserIdOrderByCreatedDateDesc(Long userId) {
        return jpaEditorRequestRepository.findByUserIdOrderByCreatedDateDesc(userId);
    }

    @Override
    public void deleteById(Long id) {
        jpaEditorRequestRepository.deleteById(id);
    }
}
