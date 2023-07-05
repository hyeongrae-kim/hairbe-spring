package com.example.hairbackend.application.hair;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.repository.HairBookRepository;
import com.example.hairbackend.domain.hair.service.HairBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HairBookServiceImpl implements HairBookService {
    private final HairBookRepository hairBookRepository;
    @Override
    public List<HairBook> getHairBookListBySearch(HairStyle hairLength, HairStyle bang, HairStyle layered, HairStyle perm) {
        return hairBookRepository.findByTags(hairLength, bang, layered, perm);
    }
}
