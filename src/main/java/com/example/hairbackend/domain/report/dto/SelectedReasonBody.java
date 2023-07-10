package com.example.hairbackend.domain.report.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
public class SelectedReasonBody {
    private String title;
    private List<String> summery;
    private List<String> paragraphs;
}
