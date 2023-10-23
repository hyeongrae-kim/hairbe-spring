package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceEyesSizeType;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceEyesReport {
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

    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    private Language language;
}
