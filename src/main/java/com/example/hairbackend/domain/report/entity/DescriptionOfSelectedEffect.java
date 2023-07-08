package com.example.hairbackend.domain.report.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DescriptionOfSelectedEffect {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "description_of_selected_effect_id")
    private Long id;

    private Boolean isBest; // 추천으로 선택된 것인지? - 네이밍 바꿀필요 있음
    private Boolean isOverOne; // 곱했을 때 1 이상의 경우에 대한 것인지(중립 때문 존재) - 네이밍 바꿀필요 있음
    private String subMessage;
    private String message;
}
