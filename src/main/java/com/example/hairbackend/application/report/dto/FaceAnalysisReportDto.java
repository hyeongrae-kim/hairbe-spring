package com.example.hairbackend.application.report.dto;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.report.entity.*;
import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
// 얼굴형 분석 결과보고서 전달하는 DTO
public class FaceAnalysisReportDto {

    // 1. 얼굴형 분석 보고서
    private FaceShapeReport faceShapeReportDto;

    // 2. 상중하 분석 보고서
    private FaceRatioReport faceRatioReportDto;

    // 3. 눈 크기 분석 보고서
    private FaceEyesReport faceEyesReportDto;

    // 4. 관자놀이 여백 분석 보고서
    private FaceTempleReport faceTempleReportDto;

    // 5. 인중 길이 분석 보고서
    private FacePhiltrumReport facePhiltrumReportDto;

    // 6. 추천 스타일들
    private RecommendedStylesDto recommendedStylesDto;

    // 6. 비추천 스타일들
    private StylesToAvoidDto stylesToAvoidDto;
    private Long faceAnalysisId;

    @Builder
    public FaceAnalysisReportDto(FaceShapeReport faceShapeReportDto, FaceRatioReport faceRatioReportDto, FaceEyesReport faceEyesReportDto,
                                 FacePhiltrumReport facePhiltrumReportDto, FaceTempleReport faceTempleReportDto,
                                 RecommendedStylesDto recommendedStylesDto, StylesToAvoidDto stylesToAvoidDto, Long faceAnalysisId){
        this.faceShapeReportDto = faceShapeReportDto;
        this.faceRatioReportDto = faceRatioReportDto;
        this.faceEyesReportDto = faceEyesReportDto;
        this.facePhiltrumReportDto = facePhiltrumReportDto;
        this.faceTempleReportDto = faceTempleReportDto;
        this.recommendedStylesDto = recommendedStylesDto;
        this.stylesToAvoidDto = stylesToAvoidDto;
        this.faceAnalysisId = faceAnalysisId;
    }

    public static FaceAnalysisReportDto from(FaceAnalysisReport faceAnalysisReport,RecommendedStylesDto recommendedStylesDto, StylesToAvoidDto stylesToAvoidDto){
        return FaceAnalysisReportDto.builder()
                .faceShapeReportDto(faceAnalysisReport.getFaceShapeReport())
                .faceRatioReportDto(faceAnalysisReport.getFaceRatioReport())
                .faceEyesReportDto(faceAnalysisReport.getFaceEyesReport())
                .facePhiltrumReportDto(faceAnalysisReport.getFacePhiltrumReport())
                .faceTempleReportDto(faceAnalysisReport.getFaceTempleReport())
                .recommendedStylesDto(recommendedStylesDto)
                .stylesToAvoidDto(stylesToAvoidDto)
                .faceAnalysisId(faceAnalysisReport.getFaceAnalysis().getId())
                .build();
    }
}
