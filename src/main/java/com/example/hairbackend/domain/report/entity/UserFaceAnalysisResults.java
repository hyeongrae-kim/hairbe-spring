package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.face.entity.Enum.FaceTempleType;
import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.report.repository.FaceRatioReportRepository;
import com.example.hairbackend.domain.report.repository.FaceShapeReportRepository;
import com.example.hairbackend.domain.report.repository.FaceTempleReportRepository;
import com.example.hairbackend.domain.report.repository.UserFaceAnalysisResultRepository;
import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

// 이게 DetailReport이 하던 entity의 역할을 하게 될 것.
// 1 ~ 5번 결과만 있는 enttity id 저장
// 그리고 사용자별 유효한 특징 저장해놓은 곳에 자체 id 조회해 결과 가져와서 dto로 묶어서 전송
@Entity
@Getter
@Setter
@NoArgsConstructor
public class UserFaceAnalysisResults extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_face_analysis_results_id")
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

    @Builder
    UserFaceAnalysisResults(User user, FaceShapeReport faceShapeReport, FaceRatioReport faceRatioReport, FaceFeatureReport faceFeatureReport, FaceTempleReport faceTempleReport, FacePhiltrumReport facePhiltrumReport){
        this.user = user;
        this.faceShapeReport = faceShapeReport;
        this.faceRatioReport = faceRatioReport;
        this.faceFeatureReport = faceFeatureReport;
        this.faceTempleReport = faceTempleReport;
        this.facePhiltrumReport = facePhiltrumReport;
    }

}
