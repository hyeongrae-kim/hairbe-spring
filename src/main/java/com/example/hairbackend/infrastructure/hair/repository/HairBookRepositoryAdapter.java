package com.example.hairbackend.infrastructure.hair.repository;

import com.example.hairbackend.domain.common.exception.HairBookNotFoundException;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.repository.HairBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HairBookRepositoryAdapter implements HairBookRepository {
    private final JpaHairBookRepository jpaHairBookRepository;
    private final QueryDslHairBookRepository queryDslHairBookRepository;

    @Override
    public List<HairBook> findByTags(HairStyle hairLength, HairStyle bang, HairStyle layered, HairStyle perm) {
        return queryDslHairBookRepository.findByTags(hairLength, bang, layered, perm);

    }

    @Override
    public HairBook findById(Long hairBookId) {
        return jpaHairBookRepository.findById(hairBookId).orElseThrow(() -> new HairBookNotFoundException("헤어정보를 찾지 못했습니다."));
    }
}
