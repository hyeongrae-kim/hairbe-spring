//package com.example.hairbackend.presentation.report.response;
//
//import com.example.hairbackend.domain.report.dto.DetailReport;
//import lombok.Builder;
//import lombok.Getter;
//
//@Builder
//@Getter
//public class DetailReportListResponse {
//    private Long id;
//    private String imgUrl;
//
//    public static DetailReportListResponse fromEntity(DetailReport detailReport){
//        return DetailReportListResponse.builder()
//                .id(detailReport.getId())
//                .imgUrl(detailReport.getFaceShapeReport().getImgUrl())
//                .build();
//    }
//}
