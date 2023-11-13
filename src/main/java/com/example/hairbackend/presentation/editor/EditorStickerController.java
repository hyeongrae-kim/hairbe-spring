package com.example.hairbackend.presentation.editor;

import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.application.editor.EditorStickerService;
import com.example.hairbackend.application.editor.HairStickerUrlListDto;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.editor.response.HairStickerResponse;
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
public class EditorStickerController {
    private final EditorStickerService editorStickerService;

    @Operation(summary = "가상헤어스티커 호출 API ", description = "가상헤어사진 이전 버전 s3경로")
    @GetMapping(value = "/api/v1/HairEditTool/getHairImgs")
    public ApiResponse getHairEditorImgList(@RequestParam HairStickerPart part, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<HairSticker> hairSticker = editorStickerService.getHairStickerList(part);
        return ApiResponse.success(hairSticker.stream().map(sticker -> HairStickerResponse.fromEntity(sticker)));
    }

    @Operation(summary = "가상헤어스티커 호출 API ", description = "가상헤어사진 google drive 경로")
    @GetMapping(value = "/api/v2/HairEditTool/getHairImgs")
    public ApiResponse getHairEditorImgListV2(@RequestParam HairStickerPart part, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<HairSticker> hairSticker = editorStickerService.getHairStickerList(part);
        return ApiResponse.success(hairSticker.stream().map(sticker -> HairStickerResponse.fromEntity(sticker, language)));
    }

    @Operation(summary = "헤어스티커 호출 API ", description = "헤어스티커 s3 접근 권한 url 반환")
    @GetMapping(value = "/api/v3/HairEditTool/getHairImgs")
    public ApiResponse getHairEditorImgListV3(@RequestParam HairStickerPart part, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<HairStickerUrlListDto> hairSticker = editorStickerService.getHairStickerListDownloadUrl(part, language);
        return ApiResponse.success(hairSticker.stream().map(sticker -> HairStickerResponse.fromEntity(sticker, language)));
    }

    @Operation(summary = "헤어스티커 검증 API ", description = "헤어스티커 목록 검증 api")
    @GetMapping(value = "/api/v1/HairEditTool/getHairStickerList")
    public ApiResponse getHairStickerList(@RequestParam HairStickerPart part){
        List<HairSticker> hairSticker = editorStickerService.getHairStickerList(part);
        return ApiResponse.success(hairSticker.stream().map(sticker -> sticker.getName()));
    }
}
