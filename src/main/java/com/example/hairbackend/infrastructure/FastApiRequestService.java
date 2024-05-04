package com.example.hairbackend.infrastructure;

import com.example.hairbackend.application.analysisFace.dto.FaceImageAnalysisApiRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;


@Slf4j
@Service
public class FastApiRequestService {
    @Value("${server.fastapi.url}")
    private String url;

    public FaceImageAnalysisApiRequest requestFaceImageAnalysis(MultipartFile file) throws Exception {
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
        ResponseEntity<FaceImageAnalysisApiRequest> response = restTemplate.exchange(url+"/face/analyze", HttpMethod.POST, requestEntity, FaceImageAnalysisApiRequest.class);
        FaceImageAnalysisApiRequest faceImageAnalysisApiRequest = response.getBody();
        return faceImageAnalysisApiRequest;
    }

    public String validateFaceImage(MultipartFile file) {
        try {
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
            ResponseEntity<String> response = restTemplate.exchange(url+"/image/validate", HttpMethod.POST, requestEntity, String.class);
            return response.getBody();
        } catch (Exception e){
            log.warn("FastApi Ai Server - editor iamge 검증 실패 : {}>", e);
            return "failed";
        }
    }
}