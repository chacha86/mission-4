package com.back.dto.response;

import com.back.WiseSaying;

import java.util.List;

public record WiseSayingSearchResponse(
        List<WiseSaying> wiseSayingList,
        String keywordType,
        String keyword
) {
    public static WiseSayingSearchResponse of(List<WiseSaying> wiseSayingList, String keywordType,String keyword) {
        return new WiseSayingSearchResponse(wiseSayingList, keywordType, keyword);
    }
}
