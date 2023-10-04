package com.example.hairbackend.infrastructure.editor;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.domain.editor.HairStickerRepository;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.infrastructure.messaging.Message;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.EditorRabbitMqProducer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jdi.request.DuplicateRequestException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
@RequiredArgsConstructor
public class EditToolWebuiService {

    private final EditorRabbitMqProducer editorRabbitMqProducer;
    private final FileServerService fileServerService;
    private final HairStickerRepository hairStickerRepository;
    private final UserRepository userRepository;
    private final RedisTemplate<String, String> redisTemplate;

    @Value("${server.hair.editTool.url}")
    private String url;
    @Value("${cloud.aws.s3.editor.bucket}")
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

    public List<PresignedUrlObject> getPresignedUploadUrlList(String imgName, HairStickerPart part){
        List<PresignedUrlObject> preSignedUrls = new ArrayList<>();
        for (String state:List.of("ori","mask","canny")){
            String presignedUrl = fileServerService.uploadPresignedUrl(bucket, bucketUploadName(part,imgName,state));
            preSignedUrls.add(PresignedUrlObject.create(state, presignedUrl));
        }
        return preSignedUrls;
    }

    public String getPresignedDownloadUrl(HairStickerPart part, String imgName){
        return fileServerService.getPresignedUrl(bucket, bucketResultName(part,imgName));
    }

    public boolean resultImgExist(HairStickerPart part, String imgName){
        return fileServerService.isFileExists(bucket,bucketResultName(part,imgName));
    }

    public void editHairBangSend(String imgName,String userName,String token){
        isDuplicatedRequest(imgName);
        userRepository.existsByUserNameAndToken(userName,token);

        String oriUrl = bucketUploadName(HairStickerPart.BANG,imgName,"ori");
        String maskUrl = bucketUploadName(HairStickerPart.BANG,imgName,"mask");
        String cannyUrl = bucketUploadName(HairStickerPart.BANG,imgName,"canny");

        fileServerService.fileExists(bucket,oriUrl);

        EditToolBangRequests bangReq = EditToolBangRequests.create(
            new String[]{oriUrl},maskUrl,cannyUrl,0l
        );

        Map<String, String> info = new HashMap<>();
        info.put("bucket", bucket);
        info.put("key", bucketResultName(HairStickerPart.BANG,imgName));
        info.put("imgName", imgName);

        Message message = new Message("Bang_msg", bangReq, userName, token, info);
        editorRabbitMqProducer.send(message);
    }

    public List<HairSticker> getHairStickerList(HairStickerPart part){
        return hairStickerRepository.findByPartAndUse(part,true);
    }

    private String bucketUploadName(HairStickerPart part, String imgName, String state){
        return part+"/upload/"+imgName+"_"+state+".png";
    }
    private String bucketResultName(HairStickerPart part, String imgName){
        return part+"/result/"+imgName+"_result.png";
    }

    private void isDuplicatedRequest(String requestKey) {
        String requestIdentifier = "user:" + requestKey;
        if (redisTemplate.hasKey(requestIdentifier)) {
            throw new DuplicateRequestException("Duplicate request detected for user: " + requestKey);
        } else {
            redisTemplate.opsForValue().set(requestIdentifier, "processed", 4, TimeUnit.SECONDS);
        }
    }
}