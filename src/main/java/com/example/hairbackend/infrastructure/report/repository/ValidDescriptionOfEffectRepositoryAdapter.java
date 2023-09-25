package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.ValidDescriptionOfEffect;
import com.example.hairbackend.domain.report.repository.ValidDescriptionOfEffectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class ValidDescriptionOfEffectRepositoryAdapter implements ValidDescriptionOfEffectRepository {

    private final JpaValidDescriptionOfEffectRepository jpaValidDescriptionOfEffectRepository;

    @Override
    public ValidDescriptionOfEffect save(ValidDescriptionOfEffect userValidEffects) {
        return jpaValidDescriptionOfEffectRepository.save(userValidEffects);
    }

    @Override
    public List<ValidDescriptionOfEffect> saveAll(List<ValidDescriptionOfEffect> validDescriptionOfEffect) {
        return jpaValidDescriptionOfEffectRepository.saveAll(validDescriptionOfEffect);
    }

    @Override
    public List<ValidDescriptionOfEffect> findByFaceAnalysisReportId(Long faceAnalysisReportId) {
        return jpaValidDescriptionOfEffectRepository.findByFaceAnalysisReportId(faceAnalysisReportId);
    }

    @Override
    public List<ValidDescriptionOfEffect> findByFaceAnalysisReportIdAndHairStyle(Long faceAnalysisReportId, HairStyle hairStyle) {
        List<ValidDescriptionOfEffect> validDescriptionOfEffects = findByFaceAnalysisReportId(faceAnalysisReportId);
        return validDescriptionOfEffects.stream().filter(self->self.getDescriptionOfEffect().getEffectOfStyle().getHairStyle().equals(hairStyle)).collect(Collectors.toList());
    }


}
