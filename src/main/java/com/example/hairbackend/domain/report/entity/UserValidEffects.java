package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.report.repository.EffectOfStyleRepository;
import com.example.hairbackend.domain.report.repository.UserValidEffectsRepository;
import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

// EffectOfStyleId, userId, UserFaceAnalysisResultsId, 효과 계산 결과를 저장하는 Entity
// 여기서는 사용자에게 유효하다고 판단된 값들을 저장한다.
@Entity
@Getter
@NoArgsConstructor
public class UserValidEffects extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_valid_effects_id")
    private Long id;

    // 사용자 결과보고서 id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_face_analysis_results_id")
    private UserFaceAnalysisResults userFaceAnalysisResults;

    // 유효한 검사 결과 컬럼
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_face_analysis_results_id")
    private EffectOfStyle effectOfStyle;

    // 효과 검사 결과
    private Float score;

    @Builder
    public UserValidEffects(UserFaceAnalysisResults userFaceAnalysisResults, EffectOfStyle effectOfStyle, Float score){
        this.effectOfStyle = effectOfStyle;
        this.userFaceAnalysisResults = userFaceAnalysisResults;
        this.score = score;
    }
}
