package com.example.lotterysystem.service.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/7 21:51
 */
@AllArgsConstructor
@Getter
public enum ActivityPrizeStatusEnum {

    INIT(1,"初始化"),

    COMPLETED(2,"已被抽取");

    private final Integer code;

    private final String message;

    public static ActivityPrizeStatusEnum forName(String name) {
        for(ActivityPrizeStatusEnum activityPrizeStatusEnum : ActivityPrizeStatusEnum.values()) {
            if(activityPrizeStatusEnum.name().equals(name)) {
                return activityPrizeStatusEnum;
            }
        }
        return null;
    }
}

