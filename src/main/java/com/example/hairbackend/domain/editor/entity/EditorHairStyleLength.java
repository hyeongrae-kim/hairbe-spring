package com.example.hairbackend.domain.editor.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EditorHairStyleLength extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "edit_hair_style_length_id")
    private Long id;
    private String name;
    private String displayNameKo;
    private String displayNameEn;
}
