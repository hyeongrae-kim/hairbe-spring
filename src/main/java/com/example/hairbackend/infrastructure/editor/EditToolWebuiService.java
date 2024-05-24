package com.example.hairbackend.infrastructure.editor;

import com.example.hairbackend.domain.common.exception.DetectionFaceWebClientRequestException;
import com.example.hairbackend.domain.common.exception.IncorrectAccessException;
import com.example.hairbackend.domain.common.exception.WebClientRequestException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.*;
import com.example.hairbackend.domain.editor.entity.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.entity.EditorRequest;
import com.example.hairbackend.domain.editor.entity.EditorRequestResult;
import com.example.hairbackend.domain.editor.repository.EditorHairThumbnailRepository;
import com.example.hairbackend.domain.editor.repository.EditorRequestRepository;
import com.example.hairbackend.domain.editor.repository.EditorRequestResultRepository;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.infrastructure.messaging.Message;
import com.example.hairbackend.infrastructure.messaging.MqMessage;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.EditorRabbitMqProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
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
    private final EditorHairThumbnailRepository editorHairThumbnailRepository;
    private final EditorRequestRepository editorRequestRepository;
    private final EditorRequestResultRepository editorRequestResultRepository;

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
                    } else if (response.statusCode().is4xxClientError()) {
                        log.error("AI API 4xx 에러");
                        if (response.statusCode().equals(HttpStatus.BAD_REQUEST)) {
                            throw new DetectionFaceWebClientRequestException("Bald API요청 중 AI 서버에서 얼굴을 감지하지 못했습니다.");
                        }
                        throw new WebClientRequestException("AI 서버 4XX에러");
                    } else {
                        log.error("AI API 5xx 에러");
                        throw new WebClientRequestException("AI 서버 5XX에러");
                    }
                });
    }

    //
    public String editHairBaldAsync(String originalImg, Gender gender) {
        EditToolBaldRequest baldReq = EditToolBaldRequest.create(editor_bucket + "/BALD/" + originalImg + ".png", gender);
        Map<String, String> request = exchangePostForMono("/hairbe/v1/baldapi", baldReq).block();
        return request.get("img_url").toString();
    }

    public void editHairBaldSend(String imgName, String userName, String token, Gender gender) {
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String imgUrl = "BALD/upload/" + imgName + ".png";

        fileServerService.fileExists(editor_bucket, imgUrl);

        EditToolBaldRequest baldReq = EditToolBaldRequest.create(imgUrl, gender);

        Map<String, String> attr = createAttributeMap(HairEditPart.BALD, imgName, user.getLanguage().name());

        Message message = new Message("Bald_msg", baldReq, userName, token, attr);
        editorRabbitMqProducer.sendDefaultMq(message);
    }

    public void editHairBangSend(String imgName, String userName, String token) {
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String oriUrl = bucketUploadName(HairEditPart.BANG, imgName, "ori");
        String maskUrl = bucketUploadName(HairEditPart.BANG, imgName, "mask");
        String cannyUrl = bucketUploadName(HairEditPart.BANG, imgName, "canny");

        fileServerService.fileExists(editor_bucket, oriUrl);

        EditToolBangRequests bangReq = EditToolBangRequests.create(
                oriUrl, maskUrl, cannyUrl, 0l
        );

        Map<String, String> attr = createAttributeMap(HairEditPart.BANG, imgName, user.getLanguage().name());


        Message message = new Message("Bang_msg", bangReq, userName, token, attr);
        editorRabbitMqProducer.sendDefaultMq(message);
    }

    public void editFullHairSend(String imgName, String userName, String token, HairEditPart hairEditPart) {
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);

        String oriUrl = bucketUploadName(hairEditPart, imgName, "ori");
        String maskUrl = bucketUploadName(hairEditPart, imgName, "mask");
        String cannyUrl = bucketUploadName(hairEditPart, imgName, "canny");
        log.info("oriUrl: " + oriUrl);
        log.info("maskUrl: " + maskUrl);
        log.info("cannyUrl: " + cannyUrl);

        fileServerService.fileExists(editor_bucket, oriUrl);
        fileServerService.fileExists(editor_bucket, maskUrl);
        fileServerService.fileExists(editor_bucket, cannyUrl);

        EditToolFullHairRequest fullHairReq = EditToolFullHairRequest.create(
                oriUrl, maskUrl, cannyUrl
        );

        Map<String, String> attr = createAttributeMap(hairEditPart, imgName, user.getLanguage().name());

        Message message = new Message("Full_hair_msg", fullHairReq, userName, token, attr);
        editorRabbitMqProducer.sendDefaultMq(message);
    }

    @Transactional
    public void editWomanHairSend(String imgName, String userName, String token, List<String> thumbnailNameList, Boolean freeGeneration, int imageWidth, int imageHeight) {
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);
        Language language = user.getLanguage();

        String originalImgUrl = "WOMAN/upload/" + imgName + ".png";
        fileServerService.fileExists(editor_bucket, originalImgUrl);

        // Editor Request 저장
        List<EditorHairThumbnail> editorHairThumbnails = editorHairThumbnailRepository.findAllByNames(thumbnailNameList);
        EditorRequest editorRequest = EditorRequest.builder()
                .user(user)
                .freeGeneration(freeGeneration)
                .imageName(imgName)
                .imageWidth(imageWidth)
                .imageHeight(imageHeight)
                .gender(Gender.WOMAN)
                .build();
        List<EditorRequestResult> editorRequestResults = editorHairThumbnails.stream().map(editorHairThumbnail -> EditorRequestResult.builder()
                        .editorRequest(editorRequest)
                        .thumbnailName(editorHairThumbnail.getName())
                        .displayName(language.equals(Language.KO) ? editorHairThumbnail.getDisplayNameKo() : editorHairThumbnail.getDisplayNameEn())
                        .colorDisplayName(language.equals(Language.KO) ? editorHairThumbnail.getEditorHairStyleColor().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleColor().getDisplayNameEn())
                        .lengthDisplayName(language.equals(Language.KO) ? editorHairThumbnail.getEditorHairStyleLength().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleLength().getDisplayNameEn())
                        .bangsDisplayName(language.equals(Language.KO) ? editorHairThumbnail.getEditorHairStyleBangs().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleBangs().getDisplayNameEn())
                        .styleDisplayName(language.equals(Language.KO) ? editorHairThumbnail.getEditorHairStyleCategory().getDisplayNameKo() : editorHairThumbnail.getEditorHairStyleCategory().getDisplayNameEn())
                        .imgUrl(Gender.WOMAN.name() + "/result/" + imgName + "_" + editorHairThumbnail.getName() + ".jpeg")
                        .build())
                .collect(Collectors.toList());
        editorRequestResults.forEach(editorRequestResultRepository::save);
        editorRequestRepository.save(editorRequest);
        // 요청 형식 만들기
        List<EditToolWomanHairRequest> editToolWomanHairRequests = editorRequestResults.stream()
                .map(result -> {
                    String thumbnailName = result.getThumbnailName();
                    String resultImg = result.getImgUrl();
                    EditorHairThumbnail editorHairThumbnail = editorHairThumbnailRepository.findByName(thumbnailName);
                    return EditToolWomanHairRequest.create(editorHairThumbnail, resultImg);
                })
                .collect(Collectors.toList());
        Map<String, String> attr = createV3AttributeMap(originalImgUrl, imgName);

        MqMessage mqMessage = new MqMessage(attr, editToolWomanHairRequests, userName, token);
        editorRabbitMqProducer.sendUpdateMq(mqMessage);
    }

    public void editSingleWomanHairSend(String imgName, String userName, String token, String thumbnailName) {
        User user = userRepository.findByName(userName);
        isTokenExists(user, token);
        Language language = user.getLanguage();

        EditorHairThumbnail editorHairThumbnail = editorHairThumbnailRepository.findByName(thumbnailName);
        String originalImgPath = Gender.WOMAN.name() + "/upload/" + imgName + ".png";
        String resultImgPath = Gender.WOMAN.name() + "/result/" + imgName + "_result.png";

        fileServerService.fileExists(editor_bucket, originalImgPath);

        EditToolWomanHairRequest editToolWomanHairRequest = EditToolWomanHairRequest.create(editorHairThumbnail, resultImgPath);
        List<EditToolWomanHairRequest> editToolWomanHairRequests = new ArrayList<>();
        editToolWomanHairRequests.add(editToolWomanHairRequest);
        Map<String, String> attr = createV3AttributeMap(originalImgPath, imgName);
        MqMessage mqMessage = new MqMessage(attr, editToolWomanHairRequests, userName, token);
        editorRabbitMqProducer.sendUpdateMq(mqMessage);
    }

    public void editManHairSend() {
    }


    public List<PresignedUrlObject> getPresignedUploadUrlList(String imgName, HairEditPart part) {
        List<PresignedUrlObject> preSignedUrls = new ArrayList<>();
        for (String state : List.of("ori", "mask", "canny")) {
            String presignedUrl = fileServerService.uploadPresignedUrl(editor_bucket, bucketUploadName(part, imgName, state));
            preSignedUrls.add(PresignedUrlObject.create(state, presignedUrl));
        }
        return preSignedUrls;
    }

    public PresignedUrlObject getPresignedUploadUrl(String imgName, HairEditPart part) {
        String presignedUrl = fileServerService.uploadPresignedUrl(editor_bucket, "BALD/upload/" + imgName + ".png");
        return PresignedUrlObject.create("BALD", presignedUrl);
    }

    public PresignedUrlObject getpresignedOriginImgUploadUrl(String imgName, Gender gender) {
        String presignedUrl = fileServerService.uploadPresignedUrl(editor_bucket, gender.name() + "/upload/" + imgName + ".png");
        return PresignedUrlObject.create(gender.name(), presignedUrl);
    }


    public String getPresignedDownloadUrl(HairEditPart part, String imgName) {
        return fileServerService.getPresignedUrl(editor_bucket, bucketResultName(part, imgName));
    }

    public boolean resultImgExist(HairEditPart part, String imgName) {
        return fileServerService.isFileExists(editor_bucket, bucketResultName(part, imgName));
    }

    private Map<String, String> createAttributeMap(HairEditPart hairEditPart, String imgName, String language) {
        Map<String, String> attr = new HashMap<>();
        attr.put("bucket", editor_bucket);
        attr.put("key", bucketResultName(hairEditPart, imgName));
        attr.put("imgName", imgName);
        attr.put("language", language);
        return attr;
    }

    private Map<String, String> createV3AttributeMap(String imgPath, String imgName) {
        Map<String, String> attr = new HashMap<>();
        attr.put("bucket", editor_bucket);
        attr.put("original_image_path", imgPath);
        attr.put("image_name", imgName);
        return attr;
    }

    private void isTokenExists(User user, String token) {
        if (!user.getDeviceInfo().getToken().equals(token)) {
            throw new IncorrectAccessException("잘못된 접근입니다. - 사용자를 찾을 수 없습니다.");
        }
    }

    private String bucketUploadName(HairEditPart part, String imgName, String state) {
        return part + "/upload/" + imgName + "_" + state + ".png";
    }

    private String bucketResultName(HairEditPart part, String imgName) {
        return part + "/result/" + imgName + "_result.png";
    }


}