package com.example.hairbackend.domain.report.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecommendedStyles {
    private SelectedStyleAndReason length;
    private SelectedStyleAndReason bang;
    private SelectedStyleAndReason layered;
    private SelectedStyleAndReason perm;

}
