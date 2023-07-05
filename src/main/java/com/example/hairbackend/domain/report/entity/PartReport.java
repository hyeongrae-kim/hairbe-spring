package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PartReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "part_report_id")
    private Long id;
//    private Part part;
    @Enumerated(EnumType.STRING)
    private FaceShapeType faceShapeType;
    @Enumerated(EnumType.STRING)
    private FaceRatioType faceRatioType;
    // 여러개의 이미지...
//    private String imgUrl;
    @OneToMany(mappedBy = "partReport",fetch = FetchType.LAZY)
    private PartReportImage partReportImage;
    private String title;
    private String description;
}
