package com.example.hairbackend.presentation.report;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.application.report.dto.FaceAnalysisReportDto;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.report.entity.FaceShapeReport;
import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import com.example.hairbackend.domain.report.service.FaceAnalysisReportService;
import com.example.hairbackend.domain.report.service.PartReportService;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.report.request.CreateAnalysisReportRequest;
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
                                          @RequestParam(value = "faceShapeType") FaceShapeType faceShapeType,
                                          @RequestParam(value = "language", required = false, defaultValue = "KO")Language language){
        FaceShapeReport faceShapeReport = partReportService.getPartReport(faceLengthType, faceShapeType, language);
        return ApiResponse.success(PartReportResponse.fromEntity(faceShapeReport));
    }

    /**
     * @// TODO: 2023/07/05 DetailReport(entity)로 반환 못하고, 저장되어있는 값에 이미지 url 붙여서 반환해야하므로 dto로 감싸서 보내야함.
     * @param request
     * @return
     */
    @Operation(summary = "상세보고서 생성", description = "얼굴 분석결과를 받아와 상세 보고서 작성")
    @PostMapping("/create")
    public ApiResponse createDetailReport(@RequestBody CreateAnalysisReportRequest request){
        FaceAnalysisReportDto faceAnalysisReportDTO = faceAnalysisReportService.create(request.getUsername(),request.getAnalysisFaceId());
        return ApiResponse.success(faceAnalysisReportDTO);
    }

    @Operation(summary = "상세보고서 단건 조회", description = "상세보고서 단건 조회")
    @GetMapping("") // detailReportId == userFaceAnalysisResultsId
    public ApiResponse getDetailReport(@RequestParam(required = false) String username, @RequestParam(required = false) Long faceAnalysisReportId) throws Exception {
        FaceAnalysisReportDto faceAnalysisReportDTO = faceAnalysisReportService.getFaceAnalysisReport(username,faceAnalysisReportId);
        return ApiResponse.success(faceAnalysisReportDTO);
    }

    @Operation(summary = "상세보고서 목록", description = "상세보고서 목록 보기 - 최대 5건 조회가능")
    @GetMapping("/{username}")
    public ApiResponse getDetailReportList(@PathVariable String username) throws Exception {
        List<FaceAnalysisReport> faceAnalysisReports = faceAnalysisReportService.getLatestFaceAnalysisReport(username);
        List<UserFaceAnalysisResultsResponse> responses = faceAnalysisReports.stream().map(
                        report -> UserFaceAnalysisResultsResponse.fromEntity(report))
                .collect(Collectors.toList());
        return ApiResponse.success(responses);
    }
}
