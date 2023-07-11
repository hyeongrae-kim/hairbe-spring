package com.example.hairbackend.domain.report.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Getter
@Builder
@AllArgsConstructor
public class SelectedReasonBody {
    private String title;
    private List<String> summery = new ArrayList<>();
    private List<String> paragraphs = new ArrayList<>();
}
