package com.example.lotterysystem.service.dto;


import com.example.lotterysystem.service.enums.UserIdentityEnum;
import lombok.Data;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/4 23:59
 */
@Data
public class UserDTO {

    /**
     * 用户id
     */
    private Long UserId;
    /**
     * 用户名
     */
    private String userName;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phoneNumber;


    /**
     * 身份信息
     */
    private UserIdentityEnum identity;
}

