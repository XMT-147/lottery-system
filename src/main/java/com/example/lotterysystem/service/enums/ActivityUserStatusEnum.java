package com.example.lotterysystem.service.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/7 21:54
 */
@AllArgsConstructor
@Getter
public enum ActivityUserStatusEnum {
    INIT(1,"初始化"),

    COMPLETED(2,"已被抽取");

    private final Integer code;

    private final String message;

    public static ActivityUserStatusEnum forName(String name) {
        for(ActivityUserStatusEnum activityUserStatusEnum : ActivityUserStatusEnum.values()) {
            if(activityUserStatusEnum.name().equals(name)) {
                return activityUserStatusEnum;
            }
        }
        return null;
    }
}

