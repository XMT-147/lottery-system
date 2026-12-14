package com.example.lotterysystem.common.exception;

import com.example.lotterysystem.common.errorcode.ControllerErrorCodeConstants;
import com.example.lotterysystem.common.errorcode.ErrorCode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author xuming
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ControllerException extends RuntimeException {
    /**
     * 异常码
     * @see com.example.lotterysystem.common.errorcode.ControllerErrorCodeConstants
     */
    private Integer code;
    //异常消息
    private String massage;

    //为了序列化,构造无参方法
    public ControllerException(){

    }

    public ControllerException(Integer code, String massage) {
        this.code = code;
        this.massage = massage;
    }

    public ControllerException(ErrorCode errorCode) {
        this.code = errorCode.getCode();
        this.massage = errorCode.getMsg();
    }
}

