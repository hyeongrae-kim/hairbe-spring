package com.example.hairbackend.domain.report.dto;

import lombok.*;

@Getter
@NoArgsConstructor
public class RecommendedStyles {
    private SelectedStyleAndReason length;
    private SelectedStyleAndReason bang;
    private SelectedStyleAndReason layered;
    private SelectedStyleAndReason perm;
    @Builder
    RecommendedStyles(SelectedStyleAndReason length, SelectedStyleAndReason bang, SelectedStyleAndReason layered, SelectedStyleAndReason perm){
        this.length = length;
        this.bang = bang;
        this.layered = layered;
        this.perm = perm;
    }
}
