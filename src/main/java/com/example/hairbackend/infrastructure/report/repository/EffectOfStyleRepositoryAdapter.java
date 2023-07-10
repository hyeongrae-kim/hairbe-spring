package com.example.hairbackend.infrastructure.report.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.report.repository.EffectOfStyleRepository;
import com.example.hairbackend.infrastructure.report.repository.JpaEffectOfStyleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EffectOfStyleRepositoryAdapter implements EffectOfStyleRepository {

    private final JpaEffectOfStyleRepository jpaEffectOfStyleRepository;

    @Override
    public EffectOfStyle getEffectOfStyleById(Long effectOfStyleId) {
        return jpaEffectOfStyleRepository.findEffectOfStyleById(effectOfStyleId);
    }

    @Override
    public List<EffectOfStyle> getAllEffectOfStyle() {
        return jpaEffectOfStyleRepository.findAll();
    }

//    불가능한 검색임 -> enum형에서 또 find하고 싶으면 findEffectOfStyleByHairStyle 을 진행하고 enum내에서 category를 찾아야함
//    @Override
//    public List<EffectOfStyle> getEffectsByCategory(Category category) {
//        return jpaEffectOfStyleRepository.findEffectOfStyleByHairStyleCategory(category);
//    }

    @Override
    public List<EffectOfStyle> getEffectsByHairStyle(HairStyle hairStyle) {
        return jpaEffectOfStyleRepository.findEffectOfStyleByHairStyle(hairStyle);
    }
}
