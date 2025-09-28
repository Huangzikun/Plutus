package com.glc.plutus.common;

import lombok.Data;

@Data
public class Pagination {
    private int page;
    private int pageSize;
    private long total;
    private int totalPages;

    public Pagination() {
    }

    public Pagination(int page, int pageSize, long total) {
        this.page = page;
        this.pageSize = pageSize;
        this.total = total;
        this.totalPages = (int) Math.ceil((double) total / pageSize);
    }
}