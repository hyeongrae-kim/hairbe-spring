package com.example.hairbackend.presentation.editor;

import com.example.hairbackend.application.editor.EditorThumbnailService;
import com.example.hairbackend.application.editor.EditorThumbnailUrlListDto;
import com.example.hairbackend.domain.editor.Gender;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.presentation.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
public class EditorThumbnailController {
    private final EditorThumbnailService editorThumbnailService;

    @Operation(summary = "헤어 스타일 이미지 호출 API", description = "헤어 스타일 이미지 s3 접근 권한 url 반환")
    @GetMapping(value = "/api/v3/HairEditTool/getEditorThumbnails")
    public ApiResponse getHairEditorThumbnailList(@RequestParam Gender gender, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<EditorThumbnailUrlListDto> editorThumbnails = editorThumbnailService.getHairThumbnailListUrl(gender, language);
        return ApiResponse.success(true);
    }
}
