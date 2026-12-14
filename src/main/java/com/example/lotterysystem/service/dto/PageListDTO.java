package com.example.lotterysystem.service.dto;

import lombok.Data;

import java.util.List;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/6 21:01
 */
@Data
public class PageListDTO<T> {
    /**
     * 总量
     */
    private Integer total;

    /**
     * 当前列表页
     */
    private List<T> records;

    public PageListDTO(Integer total, List<T> records) {
        this.total = total;
        this.records = records;
    }
}

