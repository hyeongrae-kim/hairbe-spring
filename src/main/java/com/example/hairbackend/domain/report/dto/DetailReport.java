package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.face.entity.*;
import com.example.hairbackend.domain.report.entity.*;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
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

    // 6. 추천된 헤어들과 그 이유
    // 추천 스타일1 - 기장
    private RecommendStyles recommendStyle;

    private StylesToAvoid stylesToAvoid;

    @Builder
    public DetailReport(User user, FaceShapeReport faceShapeReport, FaceAnalysis faceAnalysis){
        this.faceShapeReport = faceShapeReport;
    }

}
