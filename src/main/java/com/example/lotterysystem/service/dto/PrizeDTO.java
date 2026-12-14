package com.example.lotterysystem.service.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/6 21:03
 */
@Data
public class PrizeDTO {
    /**
     * 奖品id
     */
    private Long prizeId;
    /**
     * 奖品名
     */
    private String name;

    /**
     * 图片索引
     */
    private String imageUrl;

    /**
     * 价格
     */
    private BigDecimal price;
    /**
     * 描述
     */
    private String description;
}

