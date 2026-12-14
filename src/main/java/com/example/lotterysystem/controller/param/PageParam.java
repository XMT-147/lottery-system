package com.example.lotterysystem.controller.param;

import lombok.Data;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/6 20:49
 */
@Data
public class PageParam {

    /**
     * 当前页
     */
    private Integer currentPage=1;

    /**
     * 当前页数量
     */
    private Integer pageSize=10;

    /**
     * 获取偏移量
     * @return
     */
    public Integer offset(){
        return (currentPage-1)*pageSize;
    }

}

