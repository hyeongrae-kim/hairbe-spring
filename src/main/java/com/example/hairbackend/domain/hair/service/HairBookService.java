package com.example.hairbackend.domain.hair.service;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;

import java.util.List;

public interface HairBookService {
    List<HairBook> getHairBookListBySearch(HairStyle hairLength, HairStyle hairStyle, HairStyle layered, HairStyle perm);
}
