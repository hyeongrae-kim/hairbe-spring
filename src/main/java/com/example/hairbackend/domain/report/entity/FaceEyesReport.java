package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.face.entity.Enum.FaceEyesSizeType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceEyesReport extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_eyes_report_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private FaceEyesSizeType faceEyesSizeType;

    private String imgUrl;

    private String title;
    @Column(length = 1000)
    private String description;
}
