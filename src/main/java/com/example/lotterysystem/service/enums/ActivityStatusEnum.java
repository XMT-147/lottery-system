package com.example.lotterysystem.service.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/7 21:46
 */
@AllArgsConstructor
@Getter
public enum ActivityStatusEnum {


    RUNNING(1,"活动进行中"),
    COMPLETED(2,"活动已完成");


    private final Integer code;

    private final String message;
    public static ActivityStatusEnum forName(String name) {
        for(ActivityStatusEnum activityStatusEnum : ActivityStatusEnum.values()) {
            if(activityStatusEnum.name().equals(name)) {
                return activityStatusEnum;
            }
        }
        return null;
    }
}

