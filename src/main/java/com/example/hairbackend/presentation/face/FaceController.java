package com.example.hairbackend.presentation.face;

import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.service.FaceImageService;
import com.example.hairbackend.application.FastApiRequestService;
import com.example.hairbackend.domain.face.service.FileServerService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.face.request.UserFaceFeatureRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/face")
public class FaceController {
    private final FaceImageService faceImageService;
    private final FileServerService fileServerService;
    private final FastApiRequestService fastApiRequestService;
    private final UserService userService;

    @PostMapping(value = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse uploadFaceImage(@RequestPart(value = "file", required = false ) MultipartFile faceImage,
                                       @RequestPart(value = "userCode", required = false ) String username) throws IOException {
        User user = userService.findUserByName(username);
        faceImageService.createFaceImage(faceImage, user);
        return ApiResponse.success(faceImage.getOriginalFilename());
    }


    @PostMapping(value = "/analysis/report")
    public ApiResponse analysisFaceImage(@RequestBody UserFaceFeatureRequest request) throws Exception {
        FaceImage faceImage = faceImageService.getFaceImageFile(request.getName());
        MultipartFile multipartFile = fileServerService.downloadFile(faceImage.getServerFilename());
        return ApiResponse.success(
                fastApiRequestService.requestFaceAnalysisToServer(multipartFile, request.getCheekbone(), request.getJawShape())
        );
    }

}
