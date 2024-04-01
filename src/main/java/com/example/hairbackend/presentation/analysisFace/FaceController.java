package com.example.hairbackend.presentation.analysisFace;

import com.example.hairbackend.application.analysisFace.dto.FaceImageAnalysisDto;
import com.example.hairbackend.domain.analysisFace.entity.FaceAnalysis;
import com.example.hairbackend.domain.analysisFace.entity.Enum.JawShapeType;
import com.example.hairbackend.domain.analysisFace.service.FaceAnalysisService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.analysisFace.response.CreateFaceAnalysisResponse;
import com.example.hairbackend.presentation.analysisFace.response.FaceImageAnalysisResponse;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/face")
public class FaceController {
    private final FaceAnalysisService faceAnalysisService;

    @Operation(summary = "분석 사진 조회", description = "얼굴 분석 id로 사진 및 좌표값 조회")
    @GetMapping(value = "/analysis/{faceAnalysisId}")
    public ApiResponse getAnalysisFaceImage(@PathVariable Long faceAnalysisId) throws Exception {
        // 분석된 얼굴이미지, 좌표보기
        FaceImageAnalysisDto faceAnalysis = faceAnalysisService.getAnalysisFace(faceAnalysisId);
        return ApiResponse.success(FaceImageAnalysisResponse.from(faceAnalysis));
    }

    @Operation(summary = "얼굴 분석 API", description = "<<RequestPart 오류 수정해야함>> fastAPI로 얼굴분석 후 분석된 얼굴 이미지 반환")
    @PostMapping(value = "/analysis", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse analysisFaceImage(@RequestPart(value = "file") MultipartFile faceImage,
                                    @RequestPart(value = "username") String username,
                                    @RequestPart(value = "cheekbone" ) String cheekbone,
                                    @RequestPart(value = "jawShape" ) String jawShape) throws Exception {
        FaceAnalysis faceAnalysis = faceAnalysisService.analysisFace(faceImage, username, Boolean.parseBoolean(cheekbone), JawShapeType.valueOf(jawShape));
        return ApiResponse.success(CreateFaceAnalysisResponse.from(faceAnalysis.getId()));
    }
}
