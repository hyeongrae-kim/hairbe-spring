package com.example.hairbackend.application.editor;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.domain.editor.HairStickerRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EditorStickerService {

    private final FileServerService fileServerService;
    private final HairStickerRepository hairStickerRepository;

    @Value("${server.hair.editTool.url}")
    private String url;
    @Value("${cloud.aws.s3.sticker.bucket}")
    private String sticker_bucket;

    @Transactional(readOnly = true)
    public List<HairSticker> getHairStickerList(HairStickerPart part){
        return hairStickerRepository.findByPartAndUse(part,true);
    }

    @Transactional(readOnly = true)
    public List<HairStickerUrlListDto> getHairStickerListDownloadUrl(HairStickerPart part, Language language){
        if (language == null) language = Language.KO;
        List<HairSticker> hairStickers = hairStickerRepository.findByPartAndUse(part,true);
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

    private String stickerImgBucketName(HairStickerPart part, String imgName, Language language){
        return part+"/img/"+language.name()+"/"+imgName;
    }
    private String stickerPartBucketName(HairStickerPart part, String imgName){
        return part+"/part/"+imgName;
    }

}