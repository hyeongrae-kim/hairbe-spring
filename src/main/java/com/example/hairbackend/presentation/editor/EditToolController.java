package com.example.hairbackend.presentation.editor;

import com.example.hairbackend.common.CustomMultipartFile;
import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.infrastructure.editor.EditToolWebuiService;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.infrastructure.editor.HairStickerUrlListDto;
import com.example.hairbackend.infrastructure.editor.PresignedUrlObject;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.EditorRabbitMqProducer;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.editor.response.HairStickerResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
public class EditToolController {
    private final EditToolWebuiService editToolWebuiService;
    private final EditorRabbitMqProducer editorRabbitMqProducer;

/*
    @Operation(summary = "사용 X ---- 앞머리 합성 API", description = "앞머리 체험")
    @PostMapping(value = "/api/v1/HairEditTool/bang", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse editHairBangV1(@RequestPart(value = "originalImg") MultipartFile originalImg,
                                    @RequestPart(value = "maskImg") MultipartFile maskImg,
                                    @RequestPart(value = "cannyImg") MultipartFile cannyImg) throws IOException {
        Mono<String> response = editToolWebuiService.editHairBangAsync(CustomMultipartFile.getBase64(originalImg), CustomMultipartFile.getBase64(maskImg), CustomMultipartFile.getBase64(cannyImg), 0L);
        return ApiResponse.success(response.block());
    }
    */

    @Operation(summary = "V2 앞머리 합성 API - MQ ", description = "V2 합성 요청 후 MQ 대기인원 반환")
    @PostMapping(value = "/api/v2/HairEditTool/bang")
    public ApiResponse<Long> editHairBangV2(@Valid @RequestBody HairEditToolRequest request){
        editToolWebuiService.editHairBangSend(request.getImgName(),request.getUserName(),request.getToken());
        return ApiResponse.success(editorRabbitMqProducer.getQueueSize());
    }

    @Operation(summary = "앞머리 합성 대기 인원 API",description = "앞머리 합성하기위한 대기인원만 반환")
    @GetMapping(value = "/api/v1/HairEditTool/queueSize")
    public ApiResponse<Long> getEditToolQueueSize(){
        return ApiResponse.success(editorRabbitMqProducer.getQueueSize());
    }

    @Operation(summary = "가상헤어를 위한 사진 업로드 권한 요청 API ", description = "가상헤어 s3 서버 업로드 권한 요청")
    @GetMapping(value = "/api/v1/HairEditTool/presignUploadUrls")
    public ApiResponse<List<PresignedUrlObject>> getPresignUploadUrlList(@RequestParam String imgName,
                                                                         @RequestParam HairStickerPart part){
        return ApiResponse.success(editToolWebuiService.getPresignedUploadUrlList(imgName,part));
    }

    @Operation(summary = "가상헤어결과 존재여부 API ", description = "가상헤어결과 존재여부 true-결과파일존재, false-결과파일없음")
    @GetMapping(value = "/api/v1/HairEditTool/resultImgExist")
    public ApiResponse<Boolean> getResultImgExist(@RequestParam String imgName,
                                               @RequestParam HairStickerPart part){
        return ApiResponse.success(editToolWebuiService.resultImgExist(part,imgName));
    }

    @Operation(summary = "가상헤어결과사진 GET 권한 요청 API ", description = "가상헤어 결과 사진 s3 서버 다운로드 권한 요청")
    @GetMapping(value = "/api/v1/HairEditTool/presignDownloadUrl")
    public ApiResponse<String> getPresignGetUrlList(@RequestParam String imgName,
                                            @RequestParam HairStickerPart part){
        return ApiResponse.success(editToolWebuiService.getPresignedDownloadUrl(part,imgName));
    }

    @Operation(summary = "가상헤어스티커 호출 API ", description = "가상헤어사진 이전 버전 s3경로")
    @GetMapping(value = "/api/v1/HairEditTool/getHairImgs")
    public ApiResponse getHairEditorImgList(@RequestParam HairStickerPart part, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<HairSticker> hairSticker = editToolWebuiService.getHairStickerList(part);
        return ApiResponse.success(hairSticker.stream().map(sticker -> HairStickerResponse.fromEntity(sticker)));
    }

    @Operation(summary = "가상헤어스티커 호출 API ", description = "가상헤어사진 google drive 경로")
    @GetMapping(value = "/api/v2/HairEditTool/getHairImgs")
    public ApiResponse getHairEditorImgListV2(@RequestParam HairStickerPart part, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<HairSticker> hairSticker = editToolWebuiService.getHairStickerList(part);
        return ApiResponse.success(hairSticker.stream().map(sticker -> HairStickerResponse.fromEntity(sticker, language)));
    }

    @Operation(summary = "헤어스티커 호출 API ", description = "헤어스티커 s3 접근 권한 url 반환")
    @GetMapping(value = "/api/v3/HairEditTool/getHairImgs")
    public ApiResponse getHairEditorImgListV3(@RequestParam HairStickerPart part, @RequestParam(required = false, defaultValue = "KO") Language language){
        List<HairStickerUrlListDto> hairSticker = editToolWebuiService.getHairStickerListDownloadUrl(part, language);
        return ApiResponse.success(hairSticker.stream().map(sticker -> HairStickerResponse.fromEntity(sticker, language)));
    }

    @Operation(summary = "헤어스티커 검증 API ", description = "헤어스티커 목록 검증 api")
    @GetMapping(value = "/api/v1/HairEditTool/getHairStickerList")
    public ApiResponse getHairStickerList(@RequestParam HairStickerPart part){
        List<HairSticker> hairSticker = editToolWebuiService.getHairStickerList(part);
        return ApiResponse.success(hairSticker.stream().map(sticker -> sticker.getName()));
    }
}