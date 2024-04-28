package com.example.hairbackend.application.editor;

import com.example.hairbackend.application.editor.dto.EditorRequestDto;
import com.example.hairbackend.application.editor.dto.EditorRequestResultDto;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.*;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.MqRespMessage;
import com.example.hairbackend.infrastructure.messaging.rabbitmq.MqRespMessageResultImage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class EditorRequestService {
    private final EditorRequestRepository editorRequestRepository;
    private final EditorRequestResultRepository editorRequestResultRepository;
    private final UserRepository userRepository;
    private final FileServerService fileServerService;
    @Value("${cloud.aws.s3.editor.bucket}")
    private String editor_bucket;

    /**
     * 생성된 결과 확인
     *
     * @param imgName: original, result image에 사용되는 이름.
     * @return
     */
    public List<EditorRequestResultDto> getEditorRequestResult(String imgName) {
        EditorRequest editorRequest = editorRequestRepository.findByImageName(imgName);
        List<EditorRequestResult> editorRequestResults = editorRequestResultRepository.findByEditorRequestId(editorRequest.getId());
        if (editorRequest.getComplete()) {
            return editorRequestResults
                    .stream()
                    .map(editorRequestResult -> EditorRequestResultDto.fromEntity(editorRequestResult, fileServerService.getPresignedUrl(editor_bucket, editorRequestResult.getImgUrl())))
                    .collect(Collectors.toList());
        } else {
            /// TODO: 에러처리 하기
            return null;
        }
    }

    /**
     * 요청한 결과 목록 전달
     *
     * @param userName
     * @return 요청한 결과 목록
     */
    public List<EditorRequestDto> getEditorRequestsByUser(String userName) {
        User user = userRepository.findByName(userName);

        List<EditorRequestDto> editorRequestDtoList = new ArrayList<>();
        List<EditorRequest> editorRequests = editorRequestRepository.findByUserIdOrderByCreatedDateDesc(user.getId());
        for (EditorRequest editorRequest : editorRequests) {
            List<EditorRequestResult> editorRequestResults = editorRequest.getResults();
            List<EditorRequestResultDto> editorRequestResultDtoList = new ArrayList<>();
            if(editorRequest.getComplete()){
                editorRequestResultDtoList.addAll(editorRequestResults
                        .stream()
                        .map(editorRequestResult -> EditorRequestResultDto.fromEntity(editorRequestResult, fileServerService.getPresignedUrl(editor_bucket, editorRequestResult.getImgUrl())))
                        .collect(Collectors.toList()));
            }
            EditorRequestDto editorRequestDto = EditorRequestDto.fromEntity(editorRequest, editorRequestResultDtoList);
            editorRequestDtoList.add(editorRequestDto);
        }

        return editorRequestDtoList;
    }

    public Boolean checkEditorRequestCompleteByImageName(String imgName) {
        EditorRequest editorRequest = editorRequestRepository.findByImageName(imgName);
        return editorRequest.getComplete();
    }

    public EditorRequest updateCompleteByMqRespMsg(MqRespMessage mqRespMessage) {
        String imageName = mqRespMessage.getImage_name();

        EditorRequest editorRequest = editorRequestRepository.findByImageName(imageName);
        List<EditorRequestResult> editorRequestResults = editorRequestResultRepository.findByEditorRequestId(editorRequest.getId());
        for (EditorRequestResult editorRequestResult : editorRequestResults) {
            String imgResultUrl = editorRequestResult.getImgUrl();
            if (!fileServerService.fileExists(editor_bucket, imgResultUrl)) {
                // Todo: throw file not exist error
                return editorRequest;
            }
        }
        return editorRequest.updateComplete();
    }

    private String editorResultImgBucketName(Gender gender, String imageName, int index) {
        return gender.name() + "/result/" + imageName + index;
    }

}
