package com.example.hairbackend.application.report.dto;

import com.example.hairbackend.application.report.SelectedStyleAndReason;
import lombok.*;

@Getter
@NoArgsConstructor
public class RecommendedStylesDto {
    private SelectedStyleAndReason length;
    private SelectedStyleAndReason bang;
    private SelectedStyleAndReason layered;
    private SelectedStyleAndReason perm;
    @Builder
    RecommendedStylesDto(SelectedStyleAndReason length, SelectedStyleAndReason bang, SelectedStyleAndReason layered, SelectedStyleAndReason perm){
        this.length = length;
        this.bang = bang;
        this.layered = layered;
        this.perm = perm;
    }
}
