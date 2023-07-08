package com.example.hairbackend.domain.report.repository;

import com.example.hairbackend.domain.report.entity.EffectOfStyle;

import java.util.List;

public interface EffectOfStyleRepository {

    EffectOfStyle getEffectOfStyleById(Long effectOfStyleId);
    List<EffectOfStyle> getAllEffectOfStyle();
}
