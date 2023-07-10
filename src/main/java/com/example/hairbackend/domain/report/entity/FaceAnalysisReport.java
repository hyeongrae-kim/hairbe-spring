package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
// 얼굴형 분석 결과보고서.
public class FaceAnalysisReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_analysis_report_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // 1. 얼굴형 분석 보고서
    @OneToOne
    @JoinColumn(name = "face_shape_report_id")
    private FaceShapeReport faceShapeReport;

    // 2. 상중하 분석 보고서
    @OneToOne
    @JoinColumn(name = "face_ratio_report_id")
    private FaceRatioReport faceRatioReport;

    // 3. 눈 크기 분석 보고서
    @OneToOne
    @JoinColumn(name = "face_feature_report_id")
    private FaceFeatureReport faceFeatureReport;

    // 4. 관자놀이 여백 분석 보고서
    @OneToOne
    @JoinColumn(name = "face_temple_report_id")
    private FaceTempleReport faceTempleReport;

    // 5. 인중 길이 분석 보고서
    @OneToOne
    @JoinColumn(name = "face_philtrum_report_id")
    private FacePhiltrumReport facePhiltrumReport;

    // 6. 사용자 추천 / 비추천 헤어
    private HairStyle RecommendedLength;
    private String lengthWasEffectedBy;

    private HairStyle RecommendedBang;
    private String bangWasEffectedBy;

    private HairStyle RecommendedLayered;
    private String layeredWasEffectedBy;

    private HairStyle RecommendedPerm;
    private String permWasEffectedBy;

    private HairStyle worstStyle;
    private String worstWasEffectedBy;

    private HairStyle secondWorstStyle;
    private String secondWorstWasEffectedBy;

    // 7. 사용자가 추천 / 비추천 받은 스타일들에 대한 추천 이유 / 비추천 이유 설명글 id
    @OneToMany(mappedBy = "face_analysis_report")
    private List<ValidDescriptionOfEffect> ValidDescriptionOfEffects = new ArrayList<>();

    @Builder
    FaceAnalysisReport(User user, FaceShapeReport faceShapeReport, FaceRatioReport faceRatioReport, FaceFeatureReport faceFeatureReport, FaceTempleReport faceTempleReport, FacePhiltrumReport facePhiltrumReport){
        this.user = user;
        this.faceShapeReport = faceShapeReport;
        this.faceRatioReport = faceRatioReport;
        this.faceFeatureReport = faceFeatureReport;
        this.faceTempleReport = faceTempleReport;
        this.facePhiltrumReport = facePhiltrumReport;
    }

}
