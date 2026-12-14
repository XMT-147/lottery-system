package com.example.lotterysystem.controller.param;

import com.example.lotterysystem.service.enums.UserIdentityEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/2 21:24
 */
@Data
public class UserLoginParam implements Serializable {

    /**
     * 强制某身份登录,不填则不限制身份
     * @see UserIdentityEnum#name()
     */
    private String mandatoryIdentity;
}

