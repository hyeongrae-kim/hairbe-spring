package com.example.hairbackend.domain.hair.repository;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;

import java.util.List;

public interface HairBookRepository {
    List<HairBook> findByTags(HairStyle hairLength, HairStyle bang, HairStyle layered, HairStyle perm);
    HairBook findById(Long hairBookId);
}
