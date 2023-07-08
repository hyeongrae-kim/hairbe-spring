package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.common.exception.FileNotFoundException;
import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;
import com.example.hairbackend.domain.report.repository.UserFaceAnalysisResultRepository;
import com.example.hairbackend.infrastructure.report.repository.JpaUserFaceAnalysisResultsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserFaceAnalysisResultsRepositoryAdapter implements UserFaceAnalysisResultRepository {

    private final JpaUserFaceAnalysisResultsRepository jpaUserFaceAnalysisResultsRepository;

    @Override
    public UserFaceAnalysisResults save(UserFaceAnalysisResults userFaceAnalysisResults) {
        return jpaUserFaceAnalysisResultsRepository.save(userFaceAnalysisResults);
    }

    @Override
    public UserFaceAnalysisResults findById(Long userFaceAnalysisResultsId) {
        return jpaUserFaceAnalysisResultsRepository.findById(userFaceAnalysisResultsId).orElseThrow(() -> new FileNotFoundException("검사 결과를 찾지 못했습니다."));
    }

    @Override
    public List<UserFaceAnalysisResults> findAllByUserId(Long userId) {
        return jpaUserFaceAnalysisResultsRepository.findByUserId(userId);
    }
}
