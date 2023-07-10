package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.ValidDescriptionOfEffect;
import com.example.hairbackend.domain.report.repository.ValidDescriptionOfEffectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class ValidDescriptionOfEffectRepositoryAdapter implements ValidDescriptionOfEffectRepository {

    private final JpaValidDescriptionOfEffectRepository jpaValidDescriptionOfEffectRepository;

    @Override
    public ValidDescriptionOfEffect save(ValidDescriptionOfEffect userValidEffects) {
        return jpaValidDescriptionOfEffectRepository.save(userValidEffects);
    }

    @Override
    public List<ValidDescriptionOfEffect> findByFaceAnalysisReportId(Long faceAnalysisReportId) {
        return jpaValidDescriptionOfEffectRepository.findByFaceAnalysisReportId(faceAnalysisReportId);
    }
}
