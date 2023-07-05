package com.example.hairbackend.domain.hair.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
import com.example.hairbackend.domain.hair.entity.HairBook;

import java.util.List;

public interface HairBookRepository {
    List<HairBook> findByTags(HairLength hairLength, Bang bang, Cut cut, Perm perm);
}
