package com.example.hairbackend.application.hair;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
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
    public List<HairBook> getHairBookListBySearch(HairLength hairLength, Bang bang, Cut cut, Perm perm) {
        return hairBookRepository.findByTags(hairLength, bang, cut, perm);
    }
}
