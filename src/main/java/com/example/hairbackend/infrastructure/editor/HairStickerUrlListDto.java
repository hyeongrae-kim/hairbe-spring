package com.example.hairbackend.infrastructure.editor;

import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPartCategory;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class HairStickerUrlListDto {

    private String name;
    private String partPath;
    private String imgPath;
    private HairStickerPartCategory stickerCategory;

    public static HairStickerUrlListDto fromEntity(HairSticker sticker){
        HairStickerUrlListDto dto = HairStickerUrlListDto.builder()
                .name(sticker.getName())
                .partPath(sticker.getPartPath())
                .imgPath(sticker.getImgPath())
                .stickerCategory(sticker.getStickerCategory())
                .build()
                ;
        return dto;
    }

    public static HairStickerUrlListDto fromEntity(HairSticker sticker, String partPath, String imgPath){
        HairStickerUrlListDto dto = HairStickerUrlListDto.builder()
                .name(sticker.getName())
                .partPath(partPath)
                .imgPath(imgPath)
                .stickerCategory(sticker.getStickerCategory())
                .build()
                ;
        return dto;
    }
}
