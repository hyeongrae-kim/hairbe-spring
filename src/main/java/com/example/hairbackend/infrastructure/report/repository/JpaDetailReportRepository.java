package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.report.entity.DetailReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface JpaDetailReportRepository extends JpaRepository<DetailReport, Long> {
    List<DetailReport> findByUserName(String username);
}
