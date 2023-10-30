package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.domain.user.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaHairStickerRepository extends JpaRepository<HairSticker,Long> {
    List<HairSticker> findByPartAndUseAndLanguage(HairStickerPart part, Boolean use, Language language);
}
