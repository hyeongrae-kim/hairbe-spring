package com.example.hairbackend.application.editor;

import com.example.hairbackend.application.editor.dto.EditorThumbnailDto;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.EditorHairThumbnail;
import com.example.hairbackend.domain.editor.EditorHairThumbnailRepository;
import com.example.hairbackend.domain.editor.Gender;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EditorThumbnailService {
    private final FileServerService fileServerService;
    private final EditorHairThumbnailRepository editorHairThumbnailRepository;

    @Value("${cloud.aws.s3.thumbnail.bucket}")
    private String thumbnail_bucket;

    @Transactional(readOnly = true)
    public List<String> getActiveHairThumbnailList(Gender gender){
        List<EditorHairThumbnail> editorHairThumbnails = editorHairThumbnailRepository.findByGenderAndActive(gender, true);
        return editorHairThumbnails.stream()
                .map(EditorHairThumbnail::getName)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EditorThumbnailUrlListDto> getHairThumbnailListUrl(Gender gender, Language language) {
        if (language == null) language = Language.KO;
        final Language finalLanguage = language;
        List<EditorHairThumbnail> thumbnails = editorHairThumbnailRepository.findByGenderAndActive(gender, true);
        return thumbnails.stream()
                .map(thumbnail -> EditorThumbnailUrlListDto.fromEntity(
                        thumbnail,
                        fileServerService.getPresignedUrl(thumbnail_bucket, thumbnailImgBucketName(thumbnail.getName(), gender)),
                        finalLanguage
                ))
                .collect(Collectors.toList());

    }



    private String thumbnailImgBucketName(String thumbnailName, Gender gender){
       return gender+"/"+thumbnailName+".png";
    }
}
