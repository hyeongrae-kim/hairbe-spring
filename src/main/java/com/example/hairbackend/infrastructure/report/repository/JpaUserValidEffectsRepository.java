package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;
import com.example.hairbackend.domain.report.entity.UserValidEffects;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaUserValidEffectsRepository extends JpaRepository<UserValidEffects, Long> {
    // 이건 되는데
//    List<UserValidEffects> findByUserFaceAnalysisResults(UserFaceAnalysisResults userFaceAnalysisResults);

    // 이것도 가능한가요?
    List<UserValidEffects> findByUserFaceAnalysisResultsId(Long userFaceAnalysisResultsId);
}
