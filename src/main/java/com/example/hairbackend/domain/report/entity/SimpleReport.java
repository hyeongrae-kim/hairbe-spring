package com.example.hairbackend.domain.report.entity;

import lombok.Getter;

import javax.persistence.*;

@Entity
@Getter
public class SimpleReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "simple_report_id")
    private Long id;
    private FaceShapeType faceShapeType;
    private FaceRatioType faceRatioType;
    private String description;
}
