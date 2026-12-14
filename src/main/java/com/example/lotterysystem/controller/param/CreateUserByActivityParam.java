package com.example.lotterysystem.controller.param;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/7 20:51
 */
@Data
public class CreateUserByActivityParam implements Serializable {

    /**
     * 活动关联的人员id
     */
    @NotNull(message = "活动关联的人员id不能为空!")
    private Long userId;

    /**
     * 姓名
     */
    @NotBlank(message = "姓名不能为空!")
    private String userName;
}

