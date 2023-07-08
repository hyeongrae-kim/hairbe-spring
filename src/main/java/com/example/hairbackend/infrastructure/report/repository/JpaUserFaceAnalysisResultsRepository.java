package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaUserFaceAnalysisResultsRepository extends JpaRepository<UserFaceAnalysisResults, Long> {

    List<UserFaceAnalysisResults> findByUserId(Long userId);

}
