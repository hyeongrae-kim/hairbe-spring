package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.report.entity.*;
import lombok.*;

import javax.swing.text.Style;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class DetailReport {
    /**
        이게 더이상 entity가 아니고 그냥 반환하는 결과보고서 dto
        형한데 줬던 json 맞춰서 작성되어야함.
     */

    // 1. 얼굴형 분석 보고서
    private FaceShapeReport faceShapeReport;

    // 2. 상중하 분석 보고서
    private FaceRatioReport faceRatioReport;

    // 3. 눈 크기 분석 보고서
    private FaceFeatureReport faceFeatureReport;

    // 4. 관자놀이 여백 분석 보고서
    private FaceTempleReport faceTempleReport;

    // 5. 인중 길이 분석 보고서
    private FacePhiltrumReport facePhiltrumReport;

    // 6. 추천 스타일들
    private RecommendedStyles recommendedStyles;

    // 6. 비추천 스타일들
    private StylesToAvoid stylesToAvoid;

    @Builder
    public DetailReport(FaceShapeReport faceShapeReport, FaceRatioReport faceRatioReport, FaceFeatureReport faceFeatureReport,
                        FacePhiltrumReport facePhiltrumReport, FaceTempleReport faceTempleReport,
                        RecommendedStyles recommendedStyles, StylesToAvoid stylesToAvoid){
        this.faceShapeReport = faceShapeReport;
        this.faceRatioReport = faceRatioReport;
        this.faceFeatureReport = faceFeatureReport;
        this.facePhiltrumReport = facePhiltrumReport;
        this.faceTempleReport = faceTempleReport;
        this.recommendedStyles = recommendedStyles;
        this.stylesToAvoid = stylesToAvoid;
    }
}
