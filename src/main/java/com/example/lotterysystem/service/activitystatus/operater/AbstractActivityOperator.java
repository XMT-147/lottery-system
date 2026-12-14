package com.example.lotterysystem.service.activitystatus.operater;

import com.example.lotterysystem.service.dto.ConvertActivityStatusDTO;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/11 20:02
 */
public abstract class AbstractActivityOperator {

    /**
     * 控制处理顺序
     * @return
     */
    public abstract Integer sequence();

    /**
     * 是否需要转换
     * @return
     */
    public abstract Boolean needConvert(ConvertActivityStatusDTO convertActivityStatusDTO);

    /**
     * 转换方法
     * @param convertActivityStatusDTO
     * @return
     */
     public abstract Boolean convert(ConvertActivityStatusDTO convertActivityStatusDTO);


}

