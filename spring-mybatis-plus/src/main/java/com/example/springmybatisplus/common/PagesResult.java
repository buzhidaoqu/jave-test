package com.example.springmybatisplus.common;

import java.util.List;

public class PagesResult<T> {
    private Long current; // 当前页
    private Long size; // 每页大小
    private Long total; // 总条数
    private Long pages; // 总页数
    private List<T> records; // 本页数据

    public Long getCurrent() {
        return current;
    }

    public void setCurrent(Long current) {
        this.current = current;
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getPages() {
        return pages;
    }

    public void setPages(Long pages) {
        this.pages = pages;
    }

    public List<T> getRecords() {
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records;
    }
}
