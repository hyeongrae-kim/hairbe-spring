package com.example.hairbackend.application;

import com.example.hairbackend.application.face.dto.FaceImageAnalysisApiDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;


@Service
public class FastApiRequestService {
    @Value("${server.fastapi.url}")
    private String url;

    public FaceImageAnalysisApiDto requestFaceImageAnalysis(MultipartFile file) throws Exception {
        ByteArrayResource fileResource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileResource);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, httpHeaders);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<FaceImageAnalysisApiDto> response = restTemplate.exchange(url+"/face/analyze", HttpMethod.POST, requestEntity, FaceImageAnalysisApiDto.class);
        FaceImageAnalysisApiDto faceImageAnalysisApiDto = response.getBody();
        System.out.println(faceImageAnalysisApiDto.getImage());
        return faceImageAnalysisApiDto;
    }
}