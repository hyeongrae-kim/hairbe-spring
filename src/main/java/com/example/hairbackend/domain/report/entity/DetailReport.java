package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.face.entity.*;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DetailReport {
    /**
     * 사용자 얼굴형 검사 결과보고서 저장 entity
     *
     * 반환할때는 물려있는 사용자 id 통해 해당 리포트 찾고 (가장 마지막 생성된)
     * 이미지 붙여서 반환해야하므로 DTO로 변환해서 준다.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_report_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne
    @JoinColumn(name = "face_analysis_id")
    private FaceAnalysis faceAnalysis;

    // 1. 얼굴형 분석 보고서
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_shape_report_id")
    private FaceShapeReport faceShapeReport;

    // 2. 상중하 분석 보고서
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_ratio_report_id")
    private FaceRatioReport faceRatioReport;

    // 3. 눈 크기 분석 보고서
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_feature_report_id")
    private FaceFeatureReport faceFeatureReport;

    // 4. 관자놀이 여백 분석 보고서
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_temple_report_id")
    private FaceTempleReport faceTempleReport;

    // 5. 인중 길이 분석 보고서
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_philtrum_report_id")
    private FacePhiltrumReport facePhiltrumReport;

    // 6. 추천된 헤어들과 그 이유
    // 추천 스타일1 - 기장
    private HairStyle recommendedLength;
    @OneToMany(mappedBy = "detail_report")
    private List<DescriptionOfSelectedEffect> lengthDescription = new ArrayList<>();

    // 추천 스타일2 - 앞머리
    private HairStyle recommendedBang;
    @OneToMany(mappedBy = "detail_report")
    private List<DescriptionOfSelectedEffect> bangDescription = new ArrayList<>();

    // 추천 스타일3 - 레이어드
    // 레이어드와 펌은 각각 따로 추천하는 헤어를 결정하지만, 가지고 있는 내용이 적어 프론트에 둘이 묶어 전송한다.
    private HairStyle recommendedLayered;
    @OneToMany(mappedBy = "detail_report")
    private List<DescriptionOfSelectedEffect> layeredDescription = new ArrayList<>();

    // 추천 스타일4 - 펌
    private HairStyle recommendedPerm;
    @OneToMany(mappedBy = "detail_report")
    private List<DescriptionOfSelectedEffect> permDescription = new ArrayList<>();

    // 7. 피해야하는 헤어 (worst pick)와 이유들
    // 비추천 스타일1 - 가장 비추
    private HairStyle worstHairStyle;
    @OneToMany(mappedBy = "detail_report")
    private List<DescriptionOfSelectedEffect> worstDescription = new ArrayList<>();

    // 비추천 스타일2 - 두번째 비추
    private HairStyle secondWorstHairStyle;
    @OneToMany(mappedBy = "detail_report")
    private List<DescriptionOfSelectedEffect> secondWorstDescription = new ArrayList<>();

    @Builder
    public DetailReport(User user, FaceShapeReport faceShapeReport, FaceAnalysis faceAnalysis){
        this.user = user;
        this.faceShapeReport = faceShapeReport;
        this.faceAnalysis = faceAnalysis;
    }


    public void setUser(User user){
        this.user = user;
    }

}
