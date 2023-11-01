package com.example.hairbackend.infrastructure.editor;
import com.example.hairbackend.domain.common.exception.IncorrectAccessException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.domain.editor.HairStickerRepository;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.infrastructure.messaging.Message;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.EditorRabbitMqProducer;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EditToolWebuiService {

    private final EditorRabbitMqProducer editorRabbitMqProducer;
    private final FileServerService fileServerService;
    private final HairStickerRepository hairStickerRepository;
    private final UserRepository userRepository;

    @Value("${server.hair.editTool.url}")
    private String url;
    @Value("${cloud.aws.s3.editor.bucket}")
    private String editor_bucket;
    @Value("${cloud.aws.s3.sticker.bucket}")
    private String sticker_bucket;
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

    public Mono<String> editHairBangAsync(String originalImg, String maskImg, String cannyImg, Long imgSize) {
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
            String presignedUrl = fileServerService.uploadPresignedUrl(editor_bucket, bucketUploadName(part,imgName,state));
            preSignedUrls.add(PresignedUrlObject.create(state, presignedUrl));
        }
        return preSignedUrls;
    }

    public String getPresignedDownloadUrl(HairStickerPart part, String imgName){
        return fileServerService.getPresignedUrl(editor_bucket, bucketResultName(part,imgName));
    }

    public boolean resultImgExist(HairStickerPart part, String imgName){
        return fileServerService.isFileExists(editor_bucket,bucketResultName(part,imgName));
    }

    public void editHairBangSend(String imgName,String userName,String token){
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String oriUrl = bucketUploadName(HairStickerPart.BANG,imgName,"ori");
        String maskUrl = bucketUploadName(HairStickerPart.BANG,imgName,"mask");
        String cannyUrl = bucketUploadName(HairStickerPart.BANG,imgName,"canny");

        fileServerService.fileExists(editor_bucket,oriUrl);

        EditToolBangRequests bangReq = EditToolBangRequests.create(
            new String[]{oriUrl},maskUrl,cannyUrl,0l
        );

        Map<String, String> attr = new HashMap<>();
        attr.put("bucket", editor_bucket);
        attr.put("key", bucketResultName(HairStickerPart.BANG,imgName));
        attr.put("imgName", imgName);
        attr.put("language", user.getLanguage().name());

        Message message = new Message("Bang_msg", bangReq, userName, token, attr);
        editorRabbitMqProducer.send(message);
    }

    public List<HairSticker> getHairStickerList(HairStickerPart part, Language language){
        if (language == null) language = Language.KO;
        return hairStickerRepository.findByPartAndUse(part,true, language);
    }

    @Transactional(readOnly = true)
    public List<HairStickerUrlListDto> getHairStickerListDownloadUrl(HairStickerPart part, Language language){
        if (language == null) language = Language.KO;
        List<HairSticker> hairStickers = hairStickerRepository.findByPartAndUse(part,true, language);
        Language finalLanguage = language;
        return hairStickers.stream()
                .map(hairSticker -> HairStickerUrlListDto.fromEntity(
                        hairSticker,
                        fileServerService.getPresignedUrl(sticker_bucket, stickerImgBucketName(part, hairSticker.getName(), finalLanguage)),
                        fileServerService.getPresignedUrl(sticker_bucket, stickerPartBucketName(part, hairSticker.getName()))
                        )
                )
                .collect(Collectors.toList())
                ;
    }

    private void isTokenExists(User user, String token){
        if (!user.getDeviceInfo().getToken().equals(token)){
            throw new IncorrectAccessException("잘못된 접근입니다. - 사용자를 찾을 수 없습니다.");
        }
    }
    private String stickerImgBucketName(HairStickerPart part, String imgName, Language language){
        return part+"/img/"+language.name()+"/"+imgName;
    }
    private String stickerPartBucketName(HairStickerPart part, String imgName){
        return part+"/part/"+imgName;
    }

    private String bucketUploadName(HairStickerPart part, String imgName, String state){
        return part+"/upload/"+imgName+"_"+state+".png";
    }
    private String bucketResultName(HairStickerPart part, String imgName){
        return part+"/result/"+imgName+"_result.png";
    }
}