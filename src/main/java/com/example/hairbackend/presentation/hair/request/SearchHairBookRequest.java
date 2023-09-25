package com.example.hairbackend.presentation.hair.request;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Data
@NoArgsConstructor
public class SearchHairBookRequest {
    private HairStyle length;
    private HairStyle bang;
    private HairStyle layered;
    private HairStyle perm;
}
