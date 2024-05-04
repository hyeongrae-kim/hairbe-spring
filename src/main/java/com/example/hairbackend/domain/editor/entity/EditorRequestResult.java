package com.example.hairbackend.domain.editor.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.editor.entity.EditorRequest;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EditorRequestResult extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "editor_request_id")
    private EditorRequest editorRequest;

    private String thumbnailName;
    private String displayName;
    private String colorDisplayName;
    private String lengthDisplayName;
    private String bangsDisplayName;
    private String styleDisplayName;
    private String imgUrl;

    @Builder
    public EditorRequestResult(EditorRequest editorRequest, String thumbnailName, String displayName, String colorDisplayName, String lengthDisplayName, String bangsDisplayName, String styleDisplayName, String imgUrl){
        this.editorRequest = editorRequest;
        this.thumbnailName = thumbnailName;
        this.displayName = displayName;
        this.colorDisplayName = colorDisplayName;
        this.lengthDisplayName = lengthDisplayName;
        this.bangsDisplayName = bangsDisplayName;
        this.styleDisplayName = styleDisplayName;
        this.imgUrl = imgUrl;
    }
}
