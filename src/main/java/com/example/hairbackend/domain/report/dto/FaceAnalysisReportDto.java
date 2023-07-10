package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.report.entity.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
// 얼굴형 분석 결과보고서 전달하는 DTO
public class FaceAnalysisReportDto {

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
    public FaceAnalysisReportDto(FaceShapeReport faceShapeReport, FaceRatioReport faceRatioReport, FaceFeatureReport faceFeatureReport,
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
