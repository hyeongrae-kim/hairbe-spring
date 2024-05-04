package com.example.hairbackend.domain.editor.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EditorHairStyleCategory extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "edit_hair_style_category_id")
    private Long id;
    private String name;
    private String displayNameKo;
    private String displayNameEn;

//    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
//    private List<EditorHairStyleSubCategory> editorHairStyleSubCategories;
}
