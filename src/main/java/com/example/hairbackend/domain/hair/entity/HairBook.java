package com.example.hairbackend.domain.hair.entity;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;


// 헤어 검색할때 쓰는 엔티티

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
public class HairBook {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    @Column(length = 2100)
    private String img_url;
    /**
     * TODO: 각 컬럼에 들어가는 값이 카테고리 별로 철저하게 구분되어서 들어가야함...
     *      이러면 잘못 들어가는 경우 '앞머리' 컬럼에 '단발' 이 들어갈수도...
     *      다른 카테고리에 있는 스타일을 하나로 합치다보니 이렇게 됐는데...
     *      어떻게 구성하는게 가장 깔끔하지?
     */
    @Enumerated(EnumType.STRING)
    private HairStyle lengthType;
    @Enumerated(EnumType.STRING)
    private HairStyle bangType;
    @Enumerated(EnumType.STRING)
    private HairStyle layeredType;
    @Enumerated(EnumType.STRING)
    private HairStyle permType;
}
