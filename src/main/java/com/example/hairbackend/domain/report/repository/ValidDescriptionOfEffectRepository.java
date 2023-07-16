package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.ValidDescriptionOfEffect;

import java.util.List;

public interface ValidDescriptionOfEffectRepository {

    ValidDescriptionOfEffect save(ValidDescriptionOfEffect validDescriptionOfEffect);
    List<ValidDescriptionOfEffect> saveAll(List<ValidDescriptionOfEffect> validDescriptionOfEffect);
    List<ValidDescriptionOfEffect> findByFaceAnalysisReportId(Long faceAnalysisReportId);
    List<ValidDescriptionOfEffect> findByFaceAnalysisReportIdAndHairStyle(Long faceAnalysisReportId, HairStyle hairStyle);
}
