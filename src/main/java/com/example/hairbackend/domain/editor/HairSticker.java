package com.example.hairbackend.domain.editor;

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
    @Enumerated(EnumType.STRING)
    private HairStickerPart part;
    @Enumerated(EnumType.STRING)
    private HairStickerPartCategory stickerCategory;
    private Boolean use;
}
