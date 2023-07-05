package com.example.hairbackend.presentation.hair.response;

import com.example.hairbackend.domain.hair.entity.HairBook;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class SearchHairBookListResponse {
    private Long id;
    private String imgUrl;

    public static SearchHairBookListResponse fromEntity(HairBook hairBook){
        return SearchHairBookListResponse.builder()
                .id(hairBook.getId())
                .imgUrl(hairBook.getImg_url())
                .build();
    }
}
