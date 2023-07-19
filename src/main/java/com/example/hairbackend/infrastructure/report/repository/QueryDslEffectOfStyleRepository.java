package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.report.entity.QDescriptionOfEffect;
import com.example.hairbackend.domain.report.entity.QEffectOfStyle;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.List;

@Component
@RequiredArgsConstructor
public class QueryDslEffectOfStyleRepository {
    private final EntityManager em;
    public List<EffectOfStyle> findEffectOfStyleAndDescriptionByHairStyle(HairStyle hairStyle) {
        JPAQueryFactory queryFactory = new JPAQueryFactory(em);
        QEffectOfStyle effectOfStyle = QEffectOfStyle.effectOfStyle;
        QDescriptionOfEffect descriptionOfEffect = QDescriptionOfEffect.descriptionOfEffect;

        return queryFactory
                .selectFrom(effectOfStyle)
                .leftJoin(effectOfStyle.descriptionOfEffect, descriptionOfEffect).fetchJoin()
                .where(effectOfStyle.hairStyle.eq(hairStyle))
                .fetch();
    }
}
