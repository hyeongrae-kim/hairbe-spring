package com.example.hairbackend.presentation.hair;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.HairBook;
import com.example.hairbackend.domain.hair.service.HairBookService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.hair.response.SearchHairBookListResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("/hairBook")
public class HairController {
    private final HairBookService hairBookService;

    @Operation(summary = "헤어북 목록 조회 및 검색", description = "머리기장, 컷,펌,앞머리로 검색")
    @GetMapping("")
    public ApiResponse getHairBookListBySearch(@RequestParam(value = "hairLength", required = false) HairStyle hairLength,
                                               @RequestParam(value = "layered", required = false) HairStyle layered,
                                               @RequestParam(value = "perm", required = false) HairStyle perm,
                                               @RequestParam(value = "hairStyle", required = false) HairStyle bang){
        List<HairBook> hairBooks = hairBookService.getHairBookListBySearch(hairLength, bang, layered, perm);
        List<SearchHairBookListResponse> responses = hairBooks.stream().map(
                hairBook -> SearchHairBookListResponse.fromEntity(hairBook))
                .collect(Collectors.toList());
        return ApiResponse.success(responses);
    }

    @Operation(summary = "헤어북 단건 조회", description = "헤어북에서 선택 후 상세보기")
    @GetMapping("/{hairBookId}")
    public ApiResponse getHairBook(@PathVariable("id") Long hairBookId){
        HairBook hairBooks = hairBookService.getHairBook(hairBookId);
        return ApiResponse.success("Ok");
    }
}
