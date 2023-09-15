package com.example.hairbackend.presentation.editor.response;

import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class HairStickerResponse {
    private String name;
    private String partPath;
    private String imgPath;

    public static HairStickerResponse fromEntity(HairSticker sticker){
        HairStickerResponse response = HairStickerResponse.builder()
                .name(sticker.getName())
                .partPath("https://hair-sticker.s3.ap-northeast-2.amazonaws.com/"+sticker.getPart()+"/part/"+sticker.getName())
                .imgPath("https://hair-sticker.s3.ap-northeast-2.amazonaws.com/"+sticker.getPart()+"/img/"+sticker.getName())
                .build();
        return response;
    }
}
