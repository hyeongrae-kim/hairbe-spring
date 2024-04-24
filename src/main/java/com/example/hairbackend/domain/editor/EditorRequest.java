package com.example.hairbackend.domain.editor;

import com.example.hairbackend.domain.common.BaseEntity;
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private Boolean complete;
    private Boolean freeGeneration;
    private String imageName;
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "editorRequest")
    private List<EditorRequestResult> results;

    @Builder
    public EditorRequest(User user, String imageName, Boolean freeGeneration, Gender gender){
        this.user = user;
        this.complete = false;
        this.freeGeneration = freeGeneration;
        this.gender = gender;
        this.imageName = imageName;
    }

    public EditorRequest setResults(List<EditorRequestResult> results){
        this.results = results;
        return this;
    }

    public EditorRequest updateComplete(){
        this.complete = true;
        return this;
    }
}
