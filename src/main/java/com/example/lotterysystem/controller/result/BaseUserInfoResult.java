package com.example.lotterysystem.controller.result;

import lombok.Data;

import java.io.Serializable;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/4 23:55
 */
@Data
public class BaseUserInfoResult implements Serializable {

    /**
     * 人员id
     */
    private Long userId;

    /**
     * 姓名
     */
    private String userName;

    /**
     * 身份信息
     */
    private String identity;
}

