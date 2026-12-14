package com.example.lotterysystem.service.dto;

import com.example.lotterysystem.service.enums.UserIdentityEnum;
import lombok.Data;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/2 21:33
 */
@Data
public class UserLoginDTO {
    /**
     * JWT令牌
     */

    private String token;

    /**
     * 登录人员身份
     */
    private UserIdentityEnum identity;
}

