package com.example.lotterysystem.controller.param;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/14 17:43
 */
@Data
public class ShowWinningRecordsParam implements Serializable {

    /**
     * 活动id
     */
    @NotNull(message = "活动id不能为空!")
    private Long activityId;

    /**
     * 奖品id
     */
    private Long prizeId;
}

