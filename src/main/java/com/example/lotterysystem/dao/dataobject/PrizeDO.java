package com.example.lotterysystem.dao.dataobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/5 22:06
 */
@Data
@EqualsAndHashCode(callSuper=true)
public class PrizeDO extends BaseDO {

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

