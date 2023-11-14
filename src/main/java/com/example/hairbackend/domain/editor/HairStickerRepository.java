package com.example.hairbackend.domain.editor;

import java.util.List;

public interface HairStickerRepository {
    List<HairSticker> findByPartAndUse(HairEditPart part, Boolean use);
}
