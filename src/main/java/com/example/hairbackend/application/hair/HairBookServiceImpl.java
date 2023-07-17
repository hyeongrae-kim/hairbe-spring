package com.example.hairbackend.application.hair;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.repository.HairBookRepository;
import com.example.hairbackend.domain.hair.service.HairBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HairBookServiceImpl implements HairBookService {
    private final HairBookRepository hairBookRepository;
    @Override
    public List<HairBook> getHairBookListBySearch(HairStyle hairLength, HairStyle bang, HairStyle layered, HairStyle perm) {
        return hairBookRepository.findByTags(hairLength, bang, layered, perm);
    }

    @Override
    public List<String> getHairImgUrlListBySearch(HairStyle hairLength, HairStyle bang, HairStyle layered, HairStyle perm) {
        return hairBookRepository.findByTags(hairLength, bang, layered, perm).stream().map(HairBook::getImg_url).collect(Collectors.toList());
    }

    @Override
    public List<String> getHairImgUrlListByHairStyle(HairStyle hairStyle) {
        if(hairStyle.getCategory().equals(Category.LENGTH)){
            return getHairImgUrlListBySearch(hairStyle, null, null, null);
        }
        else if(hairStyle.getCategory().equals(Category.BANG)){
            return getHairImgUrlListBySearch(null, hairStyle, null, null);
        }
        else if(hairStyle.getCategory().equals(Category.LAYERED)){
            return getHairImgUrlListBySearch(null, null, hairStyle, null);
        }
        else {
            return getHairImgUrlListBySearch(null, null, null, hairStyle);
        }
    }

    @Override
    public HairBook getHairBook(Long hairBookId) {
        return hairBookRepository.findById(hairBookId);
    }
}
