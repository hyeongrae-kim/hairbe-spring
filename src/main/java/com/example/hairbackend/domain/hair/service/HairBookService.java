package com.example.hairbackend.domain.hair.service;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
import com.example.hairbackend.domain.hair.entity.HairBook;

import java.util.List;

public interface HairBookService {
    List<HairBook> getHairBookListBySearch(HairLength hairLength, Bang bang, Cut cut, Perm perm);
}
