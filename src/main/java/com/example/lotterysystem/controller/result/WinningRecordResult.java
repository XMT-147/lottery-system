package com.example.lotterysystem.controller.result;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/14 17:40
 */
@Data
public class WinningRecordResult implements Serializable {
    /**
     * 中奖者id
     */
    private Long winnerId;

    /**
     * 中奖者姓名
     */
    private String winnerName;

    /**
     * 奖品名称
     */
    private String prizeName;

    /**
     * 奖品等级
     */
    private String prizeTier;

    /**
     * 中奖时间
     */
    private Date winningTime;
}

