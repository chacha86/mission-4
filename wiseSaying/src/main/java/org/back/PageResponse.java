package org.back;

import java.util.List;

public class PageResponse {

    private final int currentPage;

    private final int maxPage;

    private final List<WiseSaying> wiseSayingList;

    public PageResponse(int currentPage, int maxPage, List<WiseSaying> wiseSayingList) {
        this.currentPage = currentPage;
        this.maxPage = maxPage;
        this.wiseSayingList = wiseSayingList;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getMaxPage() {
        return maxPage;
    }

    public List<WiseSaying> getWiseSayingList() {
        return wiseSayingList;
    }
}
