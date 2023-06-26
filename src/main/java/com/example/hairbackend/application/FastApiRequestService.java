package com.example.hairbackend.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;


// 이런 서비스는 어디에 넣지..?
@Service
public class FastApiRequestService {
    @Value("${server.fastapi.url}")
    private String url;

    public ResponseEntity<String> requestFaceAnalysisToServer(MultipartFile file, String cheekbone, String jawShape) throws Exception {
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
        body.add("cheekbone", cheekbone);
        body.add("jawShape", jawShape);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, httpHeaders);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.postForEntity(url+"/face/analyze", requestEntity, String.class);

//        HttpEntity<String> response = restTemplate.postForEntity(url, requestMessage, String.class);
//
//        ObjectMapper objectMapper = new ObjectMapper();
//        objectMapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);
//        FaceRatioResponse faceRatioResponse = objectMapper.readValue(response.getBody(), FaceRatioResponse.class);
//        return faceRatioResponse;

        return response;
    }
}