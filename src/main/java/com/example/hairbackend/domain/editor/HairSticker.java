package com.example.hairbackend.domain.editor;

import com.example.hairbackend.domain.user.entity.Language;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class HairSticker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "edit_hair_sticker_id")
    private Long id;
    private String name;
    private String partPath;
    private String imgPath;
    @Enumerated(EnumType.STRING)
    private HairStickerPart part;
    @Enumerated(EnumType.STRING)
    private HairStickerPartCategory stickerCategory;
    private Boolean use;
    @Enumerated(EnumType.STRING)
    private Language language;
}
