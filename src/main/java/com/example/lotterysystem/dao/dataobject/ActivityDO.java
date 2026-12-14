package com.example.lotterysystem.dao.dataobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/7 21:37
 */
@Data
@EqualsAndHashCode(callSuper=true)
public class ActivityDO extends BaseDO{

    /**
     * 活动名称
     */
    private String activityName;

    /**
     * 活动描述
     */
    private String description;

    /**
     * 活动状态
     */
    private String status;
}

