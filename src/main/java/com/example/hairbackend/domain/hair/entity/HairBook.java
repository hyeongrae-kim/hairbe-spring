package com.example.hairbackend.domain.hair.entity;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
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
    private String img_url;
    @Enumerated(EnumType.STRING)
    private HairLength lengthType;
    @Enumerated(EnumType.STRING)
    private Bang bangType;
    @Enumerated(EnumType.STRING)
    private Cut cutType;
    @Enumerated(EnumType.STRING)
    private Perm permType;

}
