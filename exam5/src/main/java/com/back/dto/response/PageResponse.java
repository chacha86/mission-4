package com.back.dto.response;

import com.back.WiseSaying;

import java.util.List;

public record PageResponse(
        List<WiseSaying> content,
        int page,
        int size,
        int totalPages
) {
    public static PageResponse of(List<WiseSaying> content, int page, int totalPages) {
        return new PageResponse(content, page, 5, totalPages);
    }
}
