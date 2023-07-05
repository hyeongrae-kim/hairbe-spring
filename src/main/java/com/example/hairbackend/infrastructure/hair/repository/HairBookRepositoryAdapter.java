package com.example.hairbackend.infrastructure.hair.repository;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.repository.HairBookRepository;
import com.example.hairbackend.infrastructure.face.repository.JpaFaceRatioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HairBookRepositoryAdapter implements HairBookRepository {
    private final JpaHairBookRepository jpaHairBookRepository;
    private final QueryDslHairBookRepository queryDslHairBookRepository;

    @Override
    public List<HairBook> findByTags(HairLength hairLength, Bang bang, Cut cut, Perm perm) {
        return queryDslHairBookRepository.findByTags(hairLength, bang, cut, perm);

    }
}
