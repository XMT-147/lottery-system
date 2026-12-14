package com.example.lotterysystem.dao.dataobject;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/4/28 19:43
 */
@Data
public class BaseDO implements Serializable {
    /**
     * 主键
     */
    private Long id;

    /**
     * 创建时间
     */
    private Date gmtCreate;

    /**
     * 修改时间
     */
    private Date gmtModified;
}

