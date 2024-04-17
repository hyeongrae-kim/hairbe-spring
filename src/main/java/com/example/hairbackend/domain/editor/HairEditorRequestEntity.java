//package com.example.hairbackend.domain.editor;
//
//import com.example.hairbackend.domain.common.BaseEntity;
//import com.example.hairbackend.domain.user.entity.User;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//
//import javax.persistence.*;
//
//@Getter
//@NoArgsConstructor
//@Entity
//public class HairEditorRequestEntity extends BaseEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "editor_request_id")
//    private Long id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id")
//    private User user;
//
//    private Boolean complete;
//
//    private String hairStyleName;
//
//    @Enumerated(EnumType.STRING)
//    private HairStyleCategory hairStyleCategory;
//
//    @Enumerated(EnumType.STRING)
//    private Gender gender;
//
//    private String imgUrl;
//
//    private String requestId;
//
//    public HairEditorRequestEntity updateRequestComplete(){
//        this.complete = true;
//        return this;
//    }
//}
