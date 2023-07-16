package com.example.hairbackend.application.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Getter
@NoArgsConstructor
public class SelectedReasonBody {
    private String title;
    private List<String> summerys = new ArrayList<>();
    private List<String> paragraphs = new ArrayList<>();

    @Builder
    public SelectedReasonBody(String title){
        this.title = title;
    }

    public void addSummery(String summery){
        this.summerys.add(summery);
    }
    public void addParagraph(String paragraph){
        this.paragraphs.add(paragraph);
    }
}
