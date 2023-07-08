package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;

import java.util.List;
import java.util.Optional;

public interface UserFaceAnalysisResultRepository {

    UserFaceAnalysisResults save(UserFaceAnalysisResults userFaceAnalysisResults);
    UserFaceAnalysisResults findById(Long userFaceAnalysisResultsId);
    List<UserFaceAnalysisResults> findAllByUserId(Long userId);

}
