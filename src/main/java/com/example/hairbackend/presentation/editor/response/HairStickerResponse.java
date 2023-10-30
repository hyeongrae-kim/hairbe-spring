package com.example.hairbackend.presentation.editor.response;

import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.infrastructure.editor.HairStickerUrlListDto;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class HairStickerResponse {
    private String name;
    private String partPath;
    private String imgPath;
    private String stickerCategory;

    public static HairStickerResponse fromEntity(HairStickerUrlListDto sticker, Language language){
        HairStickerResponse response = HairStickerResponse.builder()
                .name(sticker.getName())
                .stickerCategory(sticker.getStickerCategory().toString())
                .partPath(sticker.getPartPath())
                .imgPath(sticker.getImgPath())
                .build();
        return response;
    }

    public static HairStickerResponse fromEntity(HairSticker sticker, Language language){
        HairStickerResponse response = HairStickerResponse.builder()
                .name(sticker.getName())
                .stickerCategory(sticker.getStickerCategory().toString())
                .partPath(sticker.getPartPath())
                .imgPath(sticker.getImgPath())
                .build();
        return response;
    }

    public static HairStickerResponse fromEntity(HairSticker sticker){
        HairStickerResponse response = HairStickerResponse.builder()
                .name(sticker.getName())
                .stickerCategory(sticker.getStickerCategory().toString())
                .partPath("https://hair-sticker.s3.ap-northeast-2.amazonaws.com/"+sticker.getPart()+"/part/"+sticker.getName())
                .imgPath("https://hair-sticker.s3.ap-northeast-2.amazonaws.com/"+sticker.getPart()+"/img/"+sticker.getName())
                .build();
        return response;
    }
}
