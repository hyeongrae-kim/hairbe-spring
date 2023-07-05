package com.example.hairbackend.presentation.hair.request;

import com.example.hairbackend.domain.hair.entity.Enum.Bang;
import com.example.hairbackend.domain.hair.entity.Enum.Cut;
import com.example.hairbackend.domain.hair.entity.Enum.HairLength;
import com.example.hairbackend.domain.hair.entity.Enum.Perm;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;

@Getter
@Data
@NoArgsConstructor
public class SearchHairBookRequest {
    private HairLength hairLength;
    private Cut cut;
    private Perm perm;
    private Bang bang;
}
