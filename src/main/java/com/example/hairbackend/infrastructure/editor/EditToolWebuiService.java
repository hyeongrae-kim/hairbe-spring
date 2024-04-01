package com.example.hairbackend.infrastructure.editor;
import com.example.hairbackend.domain.common.exception.DetectionFaceWebClientRequestException;
import com.example.hairbackend.domain.common.exception.IncorrectAccessException;
import com.example.hairbackend.domain.common.exception.WebClientRequestException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.Gender;
import com.example.hairbackend.domain.editor.HairEditPart;
import com.example.hairbackend.domain.editor.HairStickerRepository;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.infrastructure.messaging.Message;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.EditorRabbitMqProducer;
import com.example.hairbackend.infrastructure.storage.RedisService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jdi.request.DuplicateRequestException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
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
    private final RedisService redisService;

    @Value("${server.hair.editTool.url}")
    private String url;
    @Value("${cloud.aws.s3.editor.bucket}")
    private String editor_bucket;
    @Value("${cloud.aws.region.static}")
    private String region;

    private final WebClient webClient = WebClient.builder().exchangeStrategies(
            ExchangeStrategies.builder()
            .codecs(
                    configurer -> configurer.defaultCodecs().maxInMemorySize(3 * 1024 * 1024)
            ).build()
    ).build();

    private Mono<Map> exchangePostForMono(String endPoint, Object payload) throws WebClientResponseException {
        return webClient
                .post()
                .uri(url + endPoint)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(payload)
                .exchangeToMono(response -> {
                    if (response.statusCode().is2xxSuccessful()) {
                        return response.bodyToMono(Map.class);
                    }
                    else if (response.statusCode().is4xxClientError()) {
                        log.error("AI API 4xx 에러");
                        if (response.statusCode().equals(HttpStatus.BAD_REQUEST)){
                            throw new DetectionFaceWebClientRequestException("Bald API요청 중 AI 서버에서 얼굴을 감지하지 못했습니다.");
                        }
                        throw new WebClientRequestException("AI 서버 4XX에러");
                    }
                    else {
                        log.error("AI API 5xx 에러");
                        throw new WebClientRequestException("AI 서버 5XX에러");
                    }
                });
    }

    public String editHairBaldAsync(String originalImg, Gender gender) {
        EditToolBaldRequest baldReq = EditToolBaldRequest.create(editor_bucket+"/BALD/"+originalImg+".png", gender);
        Map<String, String> request = exchangePostForMono("/hairbe/v1/baldapi", baldReq).block();
        return request.get("img_url").toString();
    }

    public void editHairBaldSend(String imgName, String userName, String token, Gender gender){
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String imgUrl = "BALD/upload/"+imgName+".png";

        fileServerService.fileExists(editor_bucket,imgUrl);

        EditToolBaldRequest baldReq = EditToolBaldRequest.create(imgUrl, gender);

        Map<String, String> attr = createAttributeMap(HairEditPart.BALD,imgName,user.getLanguage().name());

        Message message = new Message("Bald_msg", baldReq, userName, token, attr);
        editorRabbitMqProducer.send(message);
    }

    public void editHairBangSend(String imgName,String userName,String token){
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String oriUrl = bucketUploadName(HairEditPart.BANG,imgName,"ori");
        String maskUrl = bucketUploadName(HairEditPart.BANG,imgName,"mask");
        String cannyUrl = bucketUploadName(HairEditPart.BANG,imgName,"canny");

        fileServerService.fileExists(editor_bucket,oriUrl);

        EditToolBangRequests bangReq = EditToolBangRequests.create(
            oriUrl,maskUrl,cannyUrl,0l
        );

        Map<String, String> attr = createAttributeMap(HairEditPart.BANG,imgName,user.getLanguage().name());


        Message message = new Message("Bang_msg", bangReq, userName, token, attr);
        editorRabbitMqProducer.send(message);
    }

    public void editFullHairSend(String imgName,String userName,String token, HairEditPart hairEditPart){
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String oriUrl = bucketUploadName(hairEditPart,imgName,"ori");
        String maskUrl = bucketUploadName(hairEditPart,imgName,"mask");
        String cannyUrl = bucketUploadName(hairEditPart,imgName,"canny");

        fileServerService.fileExists(editor_bucket,oriUrl);

        EditToolFullHairRequest fullHairReq = EditToolFullHairRequest.create(
                oriUrl,maskUrl,cannyUrl
        );

        Map<String, String> attr = createAttributeMap(hairEditPart,imgName,user.getLanguage().name());

        Message message = new Message("Full_hair_msg", fullHairReq, userName, token, attr);
        editorRabbitMqProducer.send(message);
    }


    public List<PresignedUrlObject> getPresignedUploadUrlList(String imgName, HairEditPart part){
        List<PresignedUrlObject> preSignedUrls = new ArrayList<>();
        for (String state:List.of("ori","mask","canny")){
            String presignedUrl = fileServerService.uploadPresignedUrl(editor_bucket, bucketUploadName(part,imgName,state));
            preSignedUrls.add(PresignedUrlObject.create(state, presignedUrl));
        }
        return preSignedUrls;
    }

    public PresignedUrlObject getPresignedUploadUrl(String imgName, HairEditPart part){
        String presignedUrl = fileServerService.uploadPresignedUrl(editor_bucket, "BALD/upload/"+imgName+".png");
        return PresignedUrlObject.create("BALD", presignedUrl);
    }

    public boolean resultImgExist(HairStickerPart part, String imgName){
        return fileServerService.isFileExists(bucket,bucketResultName(part,imgName));
    }

    public void editHairBangSend(String imgName,String userName,String token){
        preventDuplicatedRequest(imgName);
        userRepository.existsByUserNameAndToken(userName,token);

        String oriUrl = bucketUploadName(HairStickerPart.BANG,imgName,"ori");
        String maskUrl = bucketUploadName(HairStickerPart.BANG,imgName,"mask");
        String cannyUrl = bucketUploadName(HairStickerPart.BANG,imgName,"canny");

        fileServerService.fileExists(bucket,oriUrl);

        EditToolBangRequests bangReq = EditToolBangRequests.create(
            new String[]{oriUrl},maskUrl,cannyUrl,0l
        );

    public String getPresignedDownloadUrl(HairEditPart part, String imgName){
        return fileServerService.getPresignedUrl(editor_bucket, bucketResultName(part,imgName));
    }

    public boolean resultImgExist(HairEditPart part, String imgName){
        return fileServerService.isFileExists(editor_bucket,bucketResultName(part,imgName));
    }

    private Map<String, String> createAttributeMap(HairEditPart hairEditPart, String imgName, String language) {
        Map<String, String> attr = new HashMap<>();
        attr.put("bucket", editor_bucket);
        attr.put("key", bucketResultName(hairEditPart, imgName));
        attr.put("imgName", imgName);
        attr.put("language", language);
        return attr;
    }

    private void isTokenExists(User user, String token){
        if (!user.getDeviceInfo().getToken().equals(token)){
            throw new IncorrectAccessException("잘못된 접근입니다. - 사용자를 찾을 수 없습니다.");
        }
    }
    private String bucketUploadName(HairEditPart part, String imgName, String state){
        return part+"/upload/"+imgName+"_"+state+".png";
    }
    private String bucketResultName(HairEditPart part, String imgName){
        return part+"/result/"+imgName+"_result.png";
    }

    private void preventDuplicatedRequest(String requestKey){
        String requestIdentifier = "editor_" + requestKey;
        if (!redisService.addWithDeduplication(requestIdentifier, "processed", 4)) {
            throw new DuplicateRequestException("이미 존재하는 요청입니다 : " + requestIdentifier);
        }
    }
}