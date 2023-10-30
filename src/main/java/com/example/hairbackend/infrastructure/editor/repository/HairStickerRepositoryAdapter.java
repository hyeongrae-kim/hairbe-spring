package com.example.hairbackend.infrastructure.editor.repository;

import com.example.hairbackend.domain.editor.HairSticker;
import com.example.hairbackend.domain.editor.HairStickerPart;
import com.example.hairbackend.domain.editor.HairStickerRepository;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HairStickerRepositoryAdapter implements HairStickerRepository {
    private final JpaHairStickerRepository jpaHairStickerRepository;

    @Override
    public List<HairSticker> findByPartAndUse(HairStickerPart part, Boolean use, Language language) {
        return jpaHairStickerRepository.findByPartAndUseAndLanguage(part, use, language);
    }
}
