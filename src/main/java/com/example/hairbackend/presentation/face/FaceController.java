package com.example.hairbackend.presentation.face;

import com.example.hairbackend.domain.face.entity.FaceAnalysis;
import com.example.hairbackend.domain.face.entity.JawShapeType;
import com.example.hairbackend.domain.face.service.FaceAnalysisService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.face.request.UserFaceFeatureRequest;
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
    public ApiResponse getAnalysisFaceImage(@PathVariable Long faceAnalysisId) {
        // 분석된 얼굴이미지, 좌표보기
        FaceAnalysis faceAnalysis = faceAnalysisService.getAnalysisFace(faceAnalysisId);
        faceAnalysis.getFaceImage();
        return ApiResponse.success("");
    }

    @Operation(summary = "얼굴 분석 API", description = "<<RequestPart 오류 수정해야함>> fastAPI로 얼굴분석 후 분석된 얼굴 이미지 반환")
    @PostMapping(value = "/analysis", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse analysisFaceImage(@RequestPart(value = "file") MultipartFile faceImage,
                                    @RequestPart(value = "username") String username,
                                    @RequestPart(value = "cheekbone" ) String cheekbone,
                                    @RequestPart(value = "jawShape" ) String jawShape) throws Exception {
        FaceAnalysis faceAnalysis = faceAnalysisService.analysisFace(faceImage, username, Boolean.parseBoolean(cheekbone), JawShapeType.valueOf(jawShape));
        return ApiResponse.success(faceAnalysis);
    }
}
