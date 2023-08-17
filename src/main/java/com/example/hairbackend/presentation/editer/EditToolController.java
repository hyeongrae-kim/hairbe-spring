package com.example.hairbackend.presentation.editer;

import com.example.hairbackend.common.CustomMultipartFile;
import com.example.hairbackend.infrastructure.editer.EditToolWebuiService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.io.IOException;

@Slf4j
@RequiredArgsConstructor
@RestController
public class EditToolController {
    private final EditToolWebuiService editToolWebuiService;

    @Operation(summary = "앞머리 합성 API", description = "앞머리 체험")
    @PostMapping(value = "/api/v1/HairEditTool/bang", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse editHairBangV1(@RequestPart(value = "originalImg") MultipartFile originalImg,
                                    @RequestPart(value = "maskImg") MultipartFile maskImg,
                                    @RequestPart(value = "cannyImg") MultipartFile cannyImg,
                                    @RequestPart(value = "imgSize", required = false) Long imgSize) throws IOException {
        Mono<String> response = editToolWebuiService.editHairBang(CustomMultipartFile.getBase64(originalImg), CustomMultipartFile.getBase64(maskImg), CustomMultipartFile.getBase64(cannyImg),imgSize);
        return ApiResponse.success(response.block());
    }

    @Operation(summary = "앞머리 합성 API", description = "앞머리 체험")
    @PostMapping(value = "/api/v2/HairEditTool/bang", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse editHairBangV2(@RequestPart(value = "originalImg") MultipartFile originalImg,
                                    @RequestPart(value = "maskImg") MultipartFile maskImg,
                                    @RequestPart(value = "cannyImg") MultipartFile cannyImg) throws IOException {
        Mono<String> response = editToolWebuiService.editHairBang(CustomMultipartFile.getBase64(originalImg), CustomMultipartFile.getBase64(maskImg), CustomMultipartFile.getBase64(cannyImg),0L);
        return ApiResponse.success(response.block());
    }
}
