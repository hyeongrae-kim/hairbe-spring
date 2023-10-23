package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.analysisFace.entity.Enum.FaceShapeType;
import com.example.hairbackend.domain.user.entity.Language;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceShapeReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_shape_report_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private FaceShapeType faceShapeType;
    @Enumerated(EnumType.STRING)
    private FaceLengthType faceLengthType;

    private String imgUrl;

    private String prefix;
    private String name;
    @Column(length = 1000)
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    private Language language;
}
