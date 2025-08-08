package com.back.dto.response;

import com.back.WiseSaying;

import java.util.List;

public record WiseSayingSearchResponse(
        List<WiseSaying> wiseSayingList,
        SearchResponse searchResponse
) {
    public static WiseSayingSearchResponse of(List<WiseSaying> wiseSayingList , SearchResponse searchResponse) {
        return new WiseSayingSearchResponse(wiseSayingList, searchResponse);
    }
}
