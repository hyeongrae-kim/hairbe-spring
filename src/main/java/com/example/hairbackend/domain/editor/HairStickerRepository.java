package com.example.hairbackend.domain.editor;

import java.util.List;

public interface HairStickerRepository {
    List<HairSticker> findByPartAndUse(HairStickerPart part, Boolean use);
}
