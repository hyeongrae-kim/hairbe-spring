package com.example.hairbackend.presentation.editer;

import com.example.hairbackend.infrastructure.editer.EditToolWebuiService;
import com.example.hairbackend.presentation.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;

@Slf4j
@RequiredArgsConstructor
@RestController
public class EditToolController {
    private final EditToolWebuiService editToolWebuiService;

    @Operation(summary = "앞머리 합성 API", description = "앞머리 체험")
    @PostMapping(value = "/api/v1/HairEditTool/bang", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse editHairBang(@RequestPart(value = "originalImg") MultipartFile originalImg,
                                    @RequestPart(value = "maskImg") MultipartFile maskImg,
                                    @RequestPart(value = "cannyImg") MultipartFile cannyImg) {
        editToolWebuiService.editHairBang(originalImg,maskImg,cannyImg,0);
        return ApiResponse.success("OK");
    }
}
