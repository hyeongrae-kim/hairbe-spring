package com.example.hairbackend.infrastructure.editer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.LinkedList;
import java.util.Queue;

@Service
public class EditToolWebuiService {
    @Value("${server.hair.editTool.url}")
    private String url;
    private final Queue<Mono<ResponseEntity<String>>> requestQueue = new LinkedList<>();
    private final WebClient webClient = WebClient.create();

    private Mono<ResponseEntity<String>> sendAsyncRequest(String endPoint,HttpMethod method, Object payload) {
        Mono<ResponseEntity<String>> mono = webClient
                .method(method)
                .uri(url + endPoint)
                .bodyValue(payload)
                .exchangeToMono(response -> response.toEntity(String.class));

        requestQueue.add(mono);

        mono.doOnTerminate(() -> requestQueue.remove(mono))
                .subscribe();

        return mono;
    }

    public String editHairBang(MultipartFile originalImg, MultipartFile maskImg, MultipartFile cannyImg, int imgSize){
        ControlNetArgs arg = new ControlNetArgs();
        arg.setCannyImage(cannyImg,imgSize);

        ControlNetScript script = new ControlNetScript();
        script.setControlNetArg(new ControlNetArgs[]{arg});

        AlwaysonScripts alwaysonScripts = new AlwaysonScripts();
        alwaysonScripts.setControlnet(script);

        EditToolBangRequests bangReq = new EditToolBangRequests();
        bangReq.setImage(originalImg,maskImg);
        bangReq.setAlwaysonScripts(alwaysonScripts);

        bangReq.setLowImgParam(imgSize);
        System.out.println(this.sendAsyncRequest("/sdapi/v1/img2img",HttpMethod.POST,bangReq));

        return "";
    }
}
