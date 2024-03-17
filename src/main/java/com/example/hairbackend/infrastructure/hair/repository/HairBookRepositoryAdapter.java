package com.example.hairbackend.infrastructure.hair.repository;

import com.example.hairbackend.domain.common.exception.HairBookNotFoundException;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.repository.HairBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class HairBookRepositoryAdapter implements HairBookRepository {
    private final JpaHairBookRepository jpaHairBookRepository;
    private final QueryDslHairBookRepository queryDslHairBookRepository;

    @Override
    public List<HairBook> findByTags(HairStyle hairLength, HairStyle bang, HairStyle layered, HairStyle perm) {
        return queryDslHairBookRepository.findByTags(hairLength, bang, layered, perm);
//        return jpaHairBookRepository.findAll().stream()
//                .filter(hairBook -> (Objects.isNull(hairLength) || hairBook.getLengthType().equals(hairLength)))
//                .filter(hairBook -> (Objects.isNull(bang) || hairBook.getBangType().equals(bang)))
//                .filter(hairBook -> (Objects.isNull(layered) || hairBook.getLayeredType().equals(layered)))
//                .filter(hairBook -> (Objects.isNull(perm) || hairBook.getPermType().equals(perm)))
//                .collect(Collectors.toList());

    }

    @Override
    public HairBook findById(Long hairBookId) {
        return jpaHairBookRepository.findById(hairBookId).orElseThrow(() -> new HairBookNotFoundException("헤어정보를 찾지 못했습니다."));
    }
}
