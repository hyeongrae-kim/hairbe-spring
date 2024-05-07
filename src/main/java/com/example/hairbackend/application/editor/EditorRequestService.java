package com.example.hairbackend.application.editor;

import com.example.hairbackend.application.editor.dto.EditorRequestDto;
import com.example.hairbackend.application.editor.dto.EditorRequestResultDto;
import com.example.hairbackend.domain.common.exception.EditorRequestIncompleteException;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.entity.EditorRequest;
import com.example.hairbackend.domain.editor.entity.EditorRequestResult;
import com.example.hairbackend.domain.editor.repository.EditorRequestRepository;
import com.example.hairbackend.domain.editor.repository.EditorRequestResultRepository;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.repository.UserRepository;
import com.example.hairbackend.presentation.editor.response.EditorRequestResultResponse;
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
     */
    public EditorRequestResultResponse getEditorRequestResult(String imgName) {
        EditorRequest editorRequest = editorRequestRepository.findByImageName(imgName);
        List<EditorRequestResult> editorRequestResults = editorRequestResultRepository.findByEditorRequestId(editorRequest.getId());
        if (editorRequest.getComplete()) {
            String originalImageUrl = fileServerService.getPresignedUrl(editor_bucket, editorRequest.getUploadImgUrl());
            int imageWidth = editorRequest.getImageWidth();
            int imageHeight = editorRequest.getImageHeight();
            Boolean freeGeneration = editorRequest.getFreeGeneration();
            List<EditorRequestResultDto> results = editorRequestResults
                    .stream()
                    .map(editorRequestResult -> EditorRequestResultDto.fromEntity(editorRequestResult, fileServerService.getPresignedUrl(editor_bucket, editorRequestResult.getImgUrl())))
                    .collect(Collectors.toList());

            return EditorRequestResultResponse.builder()
                    .originImageUrl(originalImageUrl)
                    .imageWidth(imageWidth)
                    .imageHeight(imageHeight)
                    .freeGeneration(freeGeneration)
                    .editorRequestResultDtoList(results)
                    .build();
        } else {
            throw new EditorRequestIncompleteException("에디터 요청이 완료되지 않았습니다.");
        }
    }

    /**
     * 요청한 결과 목록 전달
     */
    public List<EditorRequestDto> getEditorRequestsByUser(String userName) {
        User user = userRepository.findByName(userName);

        List<EditorRequestDto> editorRequestDtoList = new ArrayList<>();
        List<EditorRequest> editorRequests = editorRequestRepository.findByUserIdOrderByCreatedDateDesc(user.getId());
        for (EditorRequest editorRequest : editorRequests) {
            List<EditorRequestResult> editorRequestResults = editorRequest.getResults();
            List<EditorRequestResultDto> editorRequestResultDtoList = new ArrayList<>();
            if (editorRequest.getComplete()) {
                editorRequestResultDtoList.addAll(editorRequestResults
                        .stream()
                        .map(editorRequestResult -> EditorRequestResultDto.fromEntity(editorRequestResult, fileServerService.getPresignedUrl(editor_bucket, editorRequestResult.getImgUrl())))
                        .collect(Collectors.toList()));
            }
            String originalImageUrl = fileServerService.getPresignedUrl(editor_bucket, editorRequest.getUploadImgUrl());
            EditorRequestDto editorRequestDto = EditorRequestDto.fromEntity(editorRequest, editorRequestResultDtoList, originalImageUrl);
            editorRequestDtoList.add(editorRequestDto);
        }

        return editorRequestDtoList;
    }

    public EditorRequest updateCompleteByImageName(String imageName) {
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

    public EditorRequest updateHasErrorByImageName(String imageName){
        EditorRequest editorRequest = editorRequestRepository.findByImageName(imageName);
        return editorRequest.updateHasError();
    }

    public Boolean deleteEditorRequest(String imageName) {
        EditorRequest editorRequest = editorRequestRepository.findByImageName(imageName);
        List<EditorRequestResult> editorRequestResults = editorRequest.getResults();
        for (EditorRequestResult editorRequestResult : editorRequestResults) {
            Long id = editorRequestResult.getId();
            editorRequestResultRepository.deleteById(id);
        }
        editorRequestRepository.deleteById(editorRequest.getId());
        return true;
    }

    public Boolean inactiveEditorRequest(String imageName){
        EditorRequest editorRequest = editorRequestRepository.findByImageName(imageName);
        editorRequest.inactiveEditorRequest();
        return true;
    }
}
