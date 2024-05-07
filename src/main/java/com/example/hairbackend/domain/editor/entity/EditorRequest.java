package com.example.hairbackend.domain.editor.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.editor.Gender;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EditorRequest extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "editor_request_id")
    private Long id;
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private Boolean complete;
    private Boolean freeGeneration;
    private Boolean hasError;
    private String imageName;
    private String uploadImgUrl;
    private int imageWidth;
    private int imageHeight;
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "editorRequest")
    private List<EditorRequestResult> results;

    @Builder
    public EditorRequest(User user, String imageName, Boolean freeGeneration, int imageWidth, int imageHeight, Gender gender){
        this.user = user;
        this.isActive = true;
        this.complete = false;
        this.hasError = false;
        this.freeGeneration = freeGeneration;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.gender = gender;
        this.imageName = imageName;
        this.uploadImgUrl = gender.name()+"/upload/"+imageName+".png";
    }

    public EditorRequest updateComplete(){
        this.complete = true;
        return this;
    }

    public EditorRequest updateHasError(){
        this.hasError = true;
        return this;
    }

    public EditorRequest inactiveEditorRequest(){
        this.isActive = false;
        return this;
    }
}
