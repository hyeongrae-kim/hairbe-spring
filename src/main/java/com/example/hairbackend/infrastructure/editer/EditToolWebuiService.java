package com.example.hairbackend.infrastructure.editer;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.LinkedList;
import java.util.Queue;

@Service
@Slf4j
public class EditToolWebuiService {
    @Value("${server.hair.editTool.url}")
    private String url;
    private final Queue<Mono<ResponseEntity<String>>> requestQueue = new LinkedList<>();

    private final WebClient webClient = WebClient.builder().exchangeStrategies(
            ExchangeStrategies.builder()
            .codecs(
                    configurer -> configurer.defaultCodecs().maxInMemorySize(1 * 1024 * 1024)
            ).build()
    ).build();

    private Mono<ResponseEntity<String>> sendAsyncRequest(String endPoint,HttpMethod method, Object payload) {
        Mono<ResponseEntity<String>> mono = webClient
                .method(method)
                .uri(url + endPoint)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(payload)
                .exchangeToMono(response -> response.toEntity(String.class));

        requestQueue.add(mono);

        mono.doOnTerminate(() -> requestQueue.remove(mono))
                .subscribe();
        return mono;
    }

    public Mono<String> editHairBang(String originalImg, String maskImg, String cannyImg, Long imgSize) throws JsonProcessingException {
        ControlNetArgs arg = new ControlNetArgs();
        arg.setCannyImage(new String[]{cannyImg}, imgSize);

        ControlNetScript script = new ControlNetScript();
        script.setControlNetArg(new ControlNetArgs[]{arg});

        AlwaysonScripts alwaysonScripts = new AlwaysonScripts();
        alwaysonScripts.setControlnet(script);

        EditToolBangRequests bangReq = new EditToolBangRequests();
        bangReq.setImage(new String[]{originalImg}, maskImg);
        bangReq.setAlwaysonScripts(alwaysonScripts);

        bangReq.setLowImgParam(imgSize);

        Mono<ResponseEntity<String>> responseMono = sendAsyncRequest("/sdapi/v1/img2img", HttpMethod.POST, bangReq);

        return responseMono.map(responseEntity -> {
            ObjectMapper om = new ObjectMapper();
            String responseBody = responseEntity.getBody();
            JsonNode jsonNode = null;
            try {
                jsonNode = om.readTree(responseBody);
                String img = jsonNode.get("images").get(0).asText();
                return img;

            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public Mono<String> testTxt2img(String originalImg, String maskImg, String cannyImg, int imgSize) throws JsonProcessingException {
        Mono<ResponseEntity<String>> responseMono = sendAsyncRequest("/sdapi/v1/txt2img", HttpMethod.POST, "{\"prompt\": \"maltese puppy\",\"steps\": 5}");

        return responseMono.map(responseEntity -> {
            ObjectMapper om = new ObjectMapper();
            String responseBody = responseEntity.getBody();
            JsonNode jsonNode = null;
            try {
                jsonNode = om.readTree(responseBody);
                String img = jsonNode.get("images").get(0).asText();
                return img;

            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        });
    }
}