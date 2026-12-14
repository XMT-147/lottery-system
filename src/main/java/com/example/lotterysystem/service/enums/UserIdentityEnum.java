package com.example.lotterysystem.service.enums;

import lombok.AllArgsConstructor;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/4/27 22:37
 */
@AllArgsConstructor
public enum UserIdentityEnum {
    ADMIN("管理员"),
    NORMAL("普通用户");

    private final String massage;

    public static UserIdentityEnum forName(String name){
        for(UserIdentityEnum userIdentityEnum : UserIdentityEnum.values()){
            if(userIdentityEnum.name().equalsIgnoreCase(name)){
                return userIdentityEnum;
            }
        }
        return null;
    }
}

