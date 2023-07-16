package com.example.hairbackend.presentation.report;

import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.application.report.dto.FaceAnalysisReportDto;
import com.example.hairbackend.domain.face.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import com.example.hairbackend.domain.report.service.FaceAnalysisReportService;
import com.example.hairbackend.domain.report.service.PartReportService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.report.request.CreateDetailReportRequest;
import com.example.hairbackend.presentation.report.response.UserFaceAnalysisResultsResponse;
import com.example.hairbackend.presentation.report.response.PartReportResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("/report")
public class ReportController {
    private final PartReportService partReportService;
    private final FaceAnalysisReportService faceAnalysisReportService;

    @Operation(summary = "요약보고서 조회", description = "공유용 요약보고서 조회")
    @GetMapping("/part")
    public ApiResponse getFaceShapeReport(@RequestParam(value = "faceLengthType") FaceLengthType faceLengthType,
                                       @RequestParam(value = "faceShapeType") FaceShapeType faceShapeType){
        FaceShapeReport faceShapeReport = partReportService.getPartReport(faceLengthType, faceShapeType);
        return ApiResponse.success(PartReportResponse.fromEntity(faceShapeReport));
    }

    /**
     * @// TODO: 2023/07/05 DetailReport(entity)로 반환 못하고, 저장되어있는 값에 이미지 url 붙여서 반환해야하므로 dto로 감싸서 보내야함.
     * @param request
     * @return
     */
    @Operation(summary = "상세보고서 생성", description = "얼굴 분석결과를 받아와 상세 보고서 작성")
    @PostMapping("/create")
    public ApiResponse createDetailReport(@RequestBody CreateDetailReportRequest request){
        FaceAnalysisReportDto faceAnalysisReportDTO = faceAnalysisReportService.create(request.getUsername(),request.getAnalysisFaceId());
        return ApiResponse.success(faceAnalysisReportDTO);
    }

    @Operation(summary = "개발 진행중 - 상세보고서 단건 조회", description = "상세보고서 단건 조회")
    @GetMapping("/{detailReportId}") // detailReportId == userFaceAnalysisResultsId
    public ApiResponse getDetailReport(@PathVariable Long detailReportId) throws Exception {
        FaceAnalysisReportDto faceAnalysisReportDTO = faceAnalysisReportService.createFaceAnalysisReportDto(detailReportId);
        return ApiResponse.success(faceAnalysisReportDTO);
    }

    @Operation(summary = "상세보고서 목록", description = "상세보고서 목록 보기 - 최대 5건 조회가능")
    @GetMapping("/{username}")
    public ApiResponse getDetailReportList(@PathVariable String username) throws Exception {
        List<FaceAnalysisReport> faceAnalysisReports = faceAnalysisReportService.getLatestFaceAnalysisReport(username);
//
//        List<UserFaceAnalysisResultsResponse> responses = faceAnalysisResults.stream().map(
//                UserFaceAnalysisResultsResponse::fromEntity
//                ).collect(Collectors.toList()).subList(0, 5);
        List<UserFaceAnalysisResultsResponse> responses = faceAnalysisReports.stream().map(
                        report -> UserFaceAnalysisResultsResponse.fromEntity(report))
                .collect(Collectors.toList());
        return ApiResponse.success(responses);
    }
}
