package com.example.hairbackend.presentation.report;

import com.example.hairbackend.domain.face.entity.FaceLengthType;
import com.example.hairbackend.domain.report.entity.DetailReport;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.service.DetailReportService;
import com.example.hairbackend.domain.report.service.PartReportService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.report.request.CreateDetailReportRequest;
import com.example.hairbackend.presentation.report.response.DetailReportListResponse;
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
    private final DetailReportService detailReportService;

    @Operation(summary = "요약보고서 조회", description = "공유용 요약보고서 조회")
    @GetMapping("/part")
    public ApiResponse getFaceShapeReport(@RequestParam(value = "faceLengthType") FaceLengthType faceLengthType,
                                       @RequestParam(value = "faceShapeType") FaceShapeType faceShapeType){
        FaceShapeReport faceShapeReport = partReportService.getPartReport(faceLengthType,faceShapeType);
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
        DetailReport detailReport = detailReportService.create(request.getUsername(),request.getAnalysisFaceId());
        return ApiResponse.success(detailReport.getId());
    }

    @Operation(summary = "개발 진행중 - 상세보고서 단건 조회", description = "상세보고서 단건 조회")
    @GetMapping("/{detailReportId}")
    public ApiResponse getDetailReport(@PathVariable Long detailReportId) throws Exception {
//        DetailReport detailReport = detailReportService.getDetailReport(detailReportId);
        return ApiResponse.success(
                null
        );
    }

    @Operation(summary = "상세보고서 목록", description = "상세보고서 목록 보기 - 최대 5건 조회가능")
    @GetMapping("/{username}")
    public ApiResponse getDetailReportList(@PathVariable String username) throws Exception {
        List<DetailReport> detailReports = detailReportService.getDetailReportList(username);
        List<DetailReportListResponse> responses = detailReports.stream().map(
                report -> DetailReportListResponse.fromEntity(report)
                ).collect(Collectors.toList());
        return ApiResponse.success(responses);
    }
}
