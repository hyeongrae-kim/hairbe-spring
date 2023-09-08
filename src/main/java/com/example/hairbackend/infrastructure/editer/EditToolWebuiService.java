package com.example.hairbackend.infrastructure.editer;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.infrastructure.editer.messaging.Message;
import com.example.hairbackend.infrastructure.editer.messaging.rabbitmq.EditerRabbitMqProducer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class EditToolWebuiService {

    private final EditerRabbitMqProducer editerRabbitMqProducer;
    private final FileServerService fileServerService;

    @Value("${server.hair.editTool.url}")
    private String url;
    @Value("${cloud.aws.s3.editer.bucket}")
    private String bucket;

    @Value("${cloud.aws.region.static}")
    private String region;


    private final Queue<Mono<ResponseEntity<String>>> requestQueue = new LinkedList<>();

    private final WebClient webClient = WebClient.builder().exchangeStrategies(
            ExchangeStrategies.builder()
            .codecs(
                    configurer -> configurer.defaultCodecs().maxInMemorySize(3 * 1024 * 1024)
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

    public Mono<String> editHairBangAsync(String originalImg, String maskImg, String cannyImg, Long imgSize) throws JsonProcessingException {
        EditToolBangRequests bangReq = EditToolBangRequests.create(
                new String[]{originalImg},maskImg,cannyImg,imgSize
        );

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

    public List<PresignedUrlObject> getPresignUploadUrlList(String imgName, EditerPart part){
        List<PresignedUrlObject> preSignedUrls = new ArrayList<>();
        for (String state:List.of("ori","mask","canny")){
            String presignedUrl = fileServerService.uploadPresignedUrl(bucket, bucketUploadName(part,imgName,state));
            preSignedUrls.add(PresignedUrlObject.create(state, presignedUrl));
        }
        return preSignedUrls;
    }

    public void editHairBangSend(String imgName,String userName,String token){
        String storgeUrl = "https://"+bucket+".s3."+region+".amazonaws.com";

        fileServerService.getPresignedFileUrl(bucket,"",bucketUploadName(EditerPart.BANG,imgName,"ori"));
        String oriUrl = fileServerService.getPresignedFileUrl(bucket,"",bucketUploadName(EditerPart.BANG,imgName,"ori"));
        String maskUrl = fileServerService.getPresignedFileUrl(bucket,"",bucketUploadName(EditerPart.BANG,imgName,"mask"));
        String cannyUrl = fileServerService.getPresignedFileUrl(bucket,"",bucketUploadName(EditerPart.BANG,imgName,"canny"));

//        String oriUrl = storgeUrl + "/"+bucketUploadName(EditerPart.BANG,imgName,"ori");
//        String maskUrl = storgeUrl + "/"+bucketUploadName(EditerPart.BANG,imgName,"mask");
//        String cannyUrl = storgeUrl + "/"+bucketUploadName(EditerPart.BANG,imgName,"canny");
        EditToolBangRequests bangReq = EditToolBangRequests.create(
            new String[]{oriUrl},maskUrl,cannyUrl,0l
        );

        Map<String, String> info = new HashMap<>();
        info.put("bucket", bucket);
        info.put("key", bucketResultName(EditerPart.BANG,imgName,"result"));
        info.put("imgName", imgName);

        Message message = new Message("Bang_msg", bangReq, userName, token, info);
        editerRabbitMqProducer.send(message);
    }

    public String bucketUploadName(EditerPart part, String imgName, String state){
        return part+"/upload/"+imgName+"_"+state+".png";
    }
    public String bucketResultName(EditerPart part, String imgName, String state){
        return part+"/result/"+imgName+"_"+state+".png";
    }
}