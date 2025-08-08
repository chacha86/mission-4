package com.back.dto.response;

import java.util.Map;

public record SearchResponse(
        String keywordType,
        String keyword,
        int pageCount
) {
    public static SearchResponse of(Map<String, String> map) {
        String keywordType = map.getOrDefault("keywordType","");
        String keyword = map.getOrDefault("keyword","");
        int pageCount = Integer.parseInt(map.getOrDefault("pageCount","1"));
        return new SearchResponse(keywordType, keyword, pageCount);
    }
}
