package com.example.hairbackend.presentation.editor;

import com.example.hairbackend.application.editor.EditorRequestService;
import com.example.hairbackend.application.editor.dto.EditorRequestDto;
import com.example.hairbackend.domain.editor.Gender;
import com.example.hairbackend.domain.editor.HairEditPart;
import com.example.hairbackend.domain.editor.service.EditorImageValidateService;
import com.example.hairbackend.infrastructure.editor.EditToolWebuiService;
import com.example.hairbackend.infrastructure.editor.PresignedUrlObject;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.EditorRabbitMqProducer;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.editor.request.EditorImageGenerationRequest;
import com.example.hairbackend.presentation.editor.request.HairEditorBaldRequest;
import com.example.hairbackend.presentation.editor.request.HairEditorRequest;
import com.example.hairbackend.presentation.editor.request.HairEditorWomanRequest;
import com.example.hairbackend.presentation.editor.response.EditorRequestResultResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
public class EditToolController {
    private final EditToolWebuiService editToolWebuiService;
    private final EditorRabbitMqProducer editorRabbitMqProducer;
    private final EditorRequestService editorRequestService;
    private final EditorImageValidateService editorImageValidateService;

    /*
        @Operation(summary = "사용 X ---- 앞머리 합성 API", description = "앞머리 체험")
        @PostMapping(value = "/api/v1/HairEditTool/bang", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
        public ApiResponse editHairBangV1(@RequestPart(value = "originalImg") MultipartFile originalImg,
                                        @RequestPart(value = "maskImg") MultipartFile maskImg,
                                        @RequestPart(value = "cannyImg") MultipartFile cannyImg) throws IOException {
            Mono<String> response = editToolWebuiService.editHairBangAsync(CustomMultipartFile.getBase64(originalImg), CustomMultipartFile.getBase64(maskImg), CustomMultipartFile.getBase64(cannyImg), 0L);
            return ApiResponse.success(response.block());
        }

        @Operation(summary = "대머리 만드는 API", description = "요청 후 이미지 다운받는 S3주소 반환")
        @PostMapping(value = "/api/v1/HairEditTool/bald")
        public ApiResponse editRemoveHair(@Valid @RequestBody HairEditToolBaldRequest request) {
            return ApiResponse.success(editToolWebuiService.editHairBangAsync(request.getImgName()));
        }
    */
    @Operation(summary = "대머리 API", description = "요청 후 대기인원반환 + 이미지 S3경로 message로 반환 key = Bald_msg")
    @PostMapping(value = "/api/v1/HairEditTool/bald")
    public ApiResponse editRemoveHair(@Valid @RequestBody HairEditorBaldRequest request) {
        editToolWebuiService.editHairBaldSend(request.getImgName(), request.getUserName(), request.getToken(), request.getGender());
        return ApiResponse.success(editorRabbitMqProducer.getDefaultMqQueueSize());
    }

    @Operation(summary = "헤어 합성 API", description = "헤어 합성 API - key = Full_hair_msg")
    @PostMapping(value = "/api/v1/HairEditTool/full-hair")
    public ApiResponse editFullHairV1(@Valid @RequestBody HairEditorRequest request) {
        editToolWebuiService.editFullHairSend(request.getImgName(), request.getUserName(), request.getToken(), HairEditPart.FULL_HAIR);
        return ApiResponse.success(editorRabbitMqProducer.getDefaultMqQueueSize());
    }


    @Operation(summary = "여자 헤어 합성 API", description = "헤어 합성(혹시몰라 분리함) API - key = Full_hair_msg")
    @PostMapping(value = "/api/v1/HairEditTool/full-hair-w")
    public ApiResponse editFullHairWoman(@Valid @RequestBody HairEditorRequest request) {
        editToolWebuiService.editFullHairSend(request.getImgName(), request.getUserName(), request.getToken(), HairEditPart.FULL_HAIR_W);
        return ApiResponse.success(editorRabbitMqProducer.getDefaultMqQueueSize());
    }

    @Operation(summary = "V2 앞머리 합성 API - MQ ", description = "V2 합성 요청 후 MQ 대기인원 반환 key = Bang_msg")
    @PostMapping(value = "/api/v2/HairEditTool/bang")
    public ApiResponse<Long> editHairBangV2(@Valid @RequestBody HairEditorRequest request) {
        editToolWebuiService.editHairBangSend(request.getImgName(), request.getUserName(), request.getToken());
        return ApiResponse.success(editorRabbitMqProducer.getDefaultMqQueueSize());
    }


    @Operation(summary = "이미지 합성 대기 인원 API", description = "앞머리 합성하기위한 대기인원만 반환")
    @GetMapping(value = "/api/v1/HairEditTool/queueSize")
    public ApiResponse<Long> getEditToolQueueSize() {
        return ApiResponse.success(editorRabbitMqProducer.getDefaultMqQueueSize());
    }

    @Operation(summary = "가상헤어를 위한 사진 업로드 권한 요청 API ", description = "가상헤어 s3 서버 업로드 권한 요청")
    @GetMapping(value = "/api/v1/HairEditTool/presignUploadUrls")
    public ApiResponse<List<PresignedUrlObject>> getPresignUploadUrlList(@RequestParam String imgName,
                                                                         @RequestParam HairEditPart part) {
        return ApiResponse.success(editToolWebuiService.getPresignedUploadUrlList(imgName, part));
    }

    @Operation(summary = "가상헤어를 위한 사진 업로드 권한 요청 API ", description = "가상헤어 s3 서버 업로드 권한 요청 - 현재는 대머리에 사용")
    @GetMapping(value = "/api/v1/HairEditTool/presignSingleUploadUrl")
    public ApiResponse<PresignedUrlObject> getPresignUploadUrl(@RequestParam String imgName,
                                                               @RequestParam HairEditPart part) {
        return ApiResponse.success(editToolWebuiService.getPresignedUploadUrl(imgName, part));
    }

    @Operation(summary = "가상헤어결과 존재여부 API ", description = "가상헤어결과 존재여부 true-결과파일존재, false-결과파일없음")
    @GetMapping(value = "/api/v1/HairEditTool/resultImgExist")
    public ApiResponse<Boolean> getResultImgExist(@RequestParam String imgName,
                                                  @RequestParam HairEditPart part) {
        return ApiResponse.success(editToolWebuiService.resultImgExist(part, imgName));
    }

    @Operation(summary = "가상헤어결과사진 GET 권한 요청 API ", description = "가상헤어 결과 사진 s3 서버 다운로드 권한 요청")
    @GetMapping(value = "/api/v1/HairEditTool/presignDownloadUrl")
    public ApiResponse<String> getPresignGetUrlList(@RequestParam String imgName,
                                                    @RequestParam HairEditPart part) {
        return ApiResponse.success(editToolWebuiService.getPresignedDownloadUrl(part, imgName));
    }

    @Operation(summary = "[V3] 가상헤어를 위한 유저 Original 사진 업로드 권한 요청 API", description = "가상헤어 s3 서버 업로드 권한 요청")
    @GetMapping(value = "/api/v3/HairEditTool/presignedOriginImgUploadUrl")
    public ApiResponse<PresignedUrlObject> getpresignedOriginImgUploadUrl(@RequestParam String imgName, @RequestParam Gender gender) {
        return ApiResponse.success(editToolWebuiService.getpresignedOriginImgUploadUrl(imgName, gender));
    }

    @Operation(summary = "[V3] 가상 헤어 남자 스타일 합성 API ", description = "가상헤어 남자 스타일 합성 요청 key = editor_man_msg")
    @PostMapping(value = "/api/v3/HairEditTool/man")
    public ApiResponse<Long> editHairMan() {
        return ApiResponse.success(editorRabbitMqProducer.getUpdateMqQueueSize());
    }

    @Operation(summary = "[V3] 가상 헤어 여자 스타일 합성 API ", description = "가상헤어 여자 스타일 합성 요청 key = editor_woman_msg")
    @PostMapping(value = "/api/v3/HairEditTool/woman")
    public ApiResponse<Long> editHairWoman(@Valid @RequestBody EditorImageGenerationRequest request) {
        editToolWebuiService.editWomanHairSend(request.getImgName(), request.getUserName(), request.getToken(), request.getThumbnailNameList(), request.getFreeGeneration(), request.getImageWidth(), request.getImageHeight());
        return ApiResponse.success(editorRabbitMqProducer.getUpdateMqQueueSize());
    }

    @Operation(summary = "[V3] 가상 헤어 여자 스타일 단일 합성 API ", description = "가상헤어 여자 스타일 합성 요청 key = editor_woman_msg")
    @PostMapping(value = "/api/v3/HairEditTool/singleWoman")
    public ApiResponse<Long> editHairWomanSingle(@Valid @RequestBody HairEditorWomanRequest request) {
        editToolWebuiService.editSingleWomanHairSend(request.getImgName(), request.getUserName(), request.getToken(), request.getThumbnailName());
        return ApiResponse.success(editorRabbitMqProducer.getUpdateMqQueueSize());
    }

    @Operation(summary = "[V3] 가상 헤어 스타일 합성 결과 받기", description = "S3에 이미지가 저장되어있지 않거나, EditorRequest의 완료값이 false이면 Exception")
    @GetMapping(value = "/api/v3/HairEditTool/getResultImages")
    public ApiResponse<EditorRequestResultResponse> getEditorResult(@RequestParam String imgName) {
        return ApiResponse.success(editorRequestService.getEditorRequestResult(imgName));
    }

    @Operation(summary = "[V3] 가상 헤어 스타일 합성 결과 히스토리 받기", description = "가상 헤어 스타일 체험 기록")
    @GetMapping(value = "/api/v3/HairEditTool/getRequestList")
    public ApiResponse<List<EditorRequestDto>> getEditorRequestList(@RequestParam String userName){
        List<EditorRequestDto> resultList = editorRequestService.getEditorRequestsByUser(userName);
        return ApiResponse.success(resultList);
    }

    @Operation(summary = "[V3] 가상 헤어 스타일 체험 결과 이미지 삭제", description = "생성된 이미지 삭제 요청")
    @DeleteMapping("/api/v3/HairEditTool/deleteRequest/{imageName}")
    public ApiResponse<Boolean> deleteEditorRequest(@PathVariable String imageName){
        Boolean result = editorRequestService.deleteEditorRequest(imageName);
        return ApiResponse.success(result);
    }

    @Operation(summary = "[V3] 가상 헤어 스타일 체험 결과 비활성화", description = "생성된 이미지 soft delete")
    @PostMapping(value = "/api/v3/HairEditTool/inActiveRequestResult")
    public ApiResponse<Boolean> inActiveEditorRequest(@RequestParam String imageName){
        Boolean result = editorRequestService.inactiveEditorRequest(imageName);
        return ApiResponse.success(result);
    }

    @Operation(summary = "[V3] 에디터 이미지 유효 확인", description = "fastApi로 이미지 유효한지 확인 후 결과 반환")
    @PostMapping(value = "/api/v3/HairEditTool/validateImage")
    public ApiResponse<String> validateEditorImage(@RequestParam(value = "file") MultipartFile image){
        String result = editorImageValidateService.validateImage(image);
        return ApiResponse.success(result);
    }
}