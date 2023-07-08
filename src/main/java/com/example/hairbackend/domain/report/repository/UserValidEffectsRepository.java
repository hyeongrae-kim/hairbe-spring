package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.UserValidEffects;

import java.util.List;

public interface UserValidEffectsRepository {

    UserValidEffects save(UserValidEffects userValidEffects);
    List<UserValidEffects> findByResultsId(Long userFaceAnalysisResultsId);
}
