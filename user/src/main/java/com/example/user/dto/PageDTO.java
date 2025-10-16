package com.example.user.dto;

import java.util.List;

public class PageDTO<T> {
    private List<T> rows;
    private Long total;
    private int page;
    private int pageSize;

    public PageDTO(){}

    public PageDTO(List<T> rows, Long total, int page, int pageSize) {
        this.rows = rows;
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
    }
    public List<T> getRows() {return rows;}
    public void setRows(List<T> rows) {this.rows = rows;}
    public Long getTotal() {return total;}
    public void setTotal(Long total) {this.total = total;}
    public int getPage() {return page;}
    public void setPage(int page) {this.page = page;}
    public int getPageSize() {return pageSize;}
    public void setPageSize(int pageSize) {this.pageSize = pageSize;}
}
