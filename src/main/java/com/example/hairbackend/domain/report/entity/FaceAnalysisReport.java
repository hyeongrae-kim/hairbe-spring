package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.embeddable.RecommendedStyles;
import com.example.hairbackend.domain.report.entity.embeddable.SelectedStyles;
import com.example.hairbackend.domain.report.entity.embeddable.StylesToAvoid;
import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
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

    // 6. 선택된 헤어스타일들 / 그 이유
    @Embedded
    private SelectedStyles selectedStyles;

    // 7. 사용자가 추천 / 비추천 받은 스타일들에 대한 추천 이유 / 비추천 이유 설명글 id
    @OneToMany(mappedBy = "faceAnalysisReport")
    private List<ValidDescriptionOfEffect> ValidDescriptionOfEffects = new ArrayList<>();

    @Builder
    FaceAnalysisReport(User user, FaceShapeReport faceShapeReport, FaceRatioReport faceRatioReport, FaceFeatureReport faceFeatureReport, FaceTempleReport faceTempleReport, FacePhiltrumReport facePhiltrumReport, SelectedStyles selectedStyles){
        this.user = user;
        this.faceShapeReport = faceShapeReport;
        this.faceRatioReport = faceRatioReport;
        this.faceFeatureReport = faceFeatureReport;
        this.faceTempleReport = faceTempleReport;
        this.facePhiltrumReport = facePhiltrumReport;
        this.selectedStyles = selectedStyles;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
