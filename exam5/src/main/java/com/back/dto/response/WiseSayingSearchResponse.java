package com.back.dto.response;

public record WiseSayingSearchResponse(
        PageResponse pageResponse,
        SearchResponse searchResponse,
        boolean hasKeywordType
) {
    public static WiseSayingSearchResponse of(PageResponse pageResponse, SearchResponse searchResponse, boolean hasKeywordType) {
        return new WiseSayingSearchResponse(pageResponse, searchResponse,hasKeywordType);
    }
}
