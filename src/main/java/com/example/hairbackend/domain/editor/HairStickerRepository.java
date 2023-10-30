package com.example.hairbackend.domain.editor;

import com.example.hairbackend.domain.user.entity.Language;

import java.util.List;

public interface HairStickerRepository {
    List<HairSticker> findByPartAndUse(HairStickerPart part, Boolean use, Language language);
}
