package com.example.lotterysystem.controller.param;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/5 21:40
 */
@Data
public class CreatePrizeParam implements Serializable {

    /**
     * 奖品
     */
    @NotBlank(message="奖品不能为空")
    private String prizeName;

    /**
     * 描述
     */

    private String description;

    /**
     * 价格
     */
    @NotNull(message="奖品价格不能为空")
    private BigDecimal price;

    private String imageUrl;
}

