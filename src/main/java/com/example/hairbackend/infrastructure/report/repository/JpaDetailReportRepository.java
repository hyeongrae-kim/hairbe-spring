package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.face.entity.FaceRatioType;
import com.example.hairbackend.domain.face.entity.FaceShapeType;
import com.example.hairbackend.domain.report.entity.DetailReport;
import com.example.hairbackend.domain.report.entity.PartReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface JpaDetailReportRepository extends JpaRepository<DetailReport, Long> {
    List<DetailReport> findByUserName(String username);
}
