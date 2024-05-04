package com.example.hairbackend.domain.editor.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.editor.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EditorHairThumbnail extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "editor_hair_thumbnail_id")
    private Long id;
    private String name;
    private String displayNameKo;
    private String displayNameEn;
    private String thumbnailPath;
    private Boolean active;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edit_hair_style_color_id")
    private EditorHairStyleColor editorHairStyleColor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edit_hair_style_bangs_id")
    private EditorHairStyleBangs editorHairStyleBangs;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edit_hair_style_length_id")
    private EditorHairStyleLength editorHairStyleLength;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edit_hair_style_category_id")
    private EditorHairStyleCategory editorHairStyleCategory;
}
