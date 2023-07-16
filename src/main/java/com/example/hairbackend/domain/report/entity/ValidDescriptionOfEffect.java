package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor
public class ValidDescriptionOfEffect extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "valid_description_of_effect_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_analysis_report_id")
    private FaceAnalysisReport faceAnalysisReport;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "description_of_effect_id")
    private DescriptionOfEffect descriptionOfEffect;

    @Builder
    public ValidDescriptionOfEffect(FaceAnalysisReport faceAnalysisReport, DescriptionOfEffect descriptionOfEffect){
        this.faceAnalysisReport = faceAnalysisReport;
        this.descriptionOfEffect = descriptionOfEffect;
    }

    public static ValidDescriptionOfEffect of(FaceAnalysisReport faceAnalysisReport, DescriptionOfEffect descriptionOfEffect){
        return ValidDescriptionOfEffect.builder()
                .descriptionOfEffect(descriptionOfEffect)
                .faceAnalysisReport(faceAnalysisReport)
                .build();
    }
}
