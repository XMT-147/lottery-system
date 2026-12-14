package com.example.lotterysystem.controller.result;

import lombok.Data;

import java.io.Serializable;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/2 21:20
 */
@Data
public class UserLoginResult implements Serializable {

    /**
     * JWT令牌
     */

    private String token;

    /**
     * 登录人员身份
     */
    private String identity;
}

