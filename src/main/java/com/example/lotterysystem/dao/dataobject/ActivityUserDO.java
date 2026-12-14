package com.example.lotterysystem.dao.dataobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/7 22:01
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ActivityUserDO extends BaseDO {

    /**
     * 关联的活动的id
     */
    private Long activityId;

    /**
     * 关联的人员的id
     */
    private Long userId;

    /**
     * 姓名
     */
    private String userName;

    /**
     * 关联的人员的状态
     */
    private String status;
}

