package com.example.lotterysystem.service.impl;

import com.example.lotterysystem.common.errorcode.ServiceErrorCodeConstants;
import com.example.lotterysystem.common.exception.ServiceException;
import com.example.lotterysystem.common.utils.*;
import com.example.lotterysystem.service.VerificationCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/1 21:14
 */
@Service
public class VerificationCodeServiceImpl implements VerificationCodeService {

    //对于redis里的key需要标准化:为了区分业务,应该给key定义前缀:
    // VerificationCode_13111111111:1234,User_13111111111:userInfo
    private static final String VERIFICATION_CODE_PREFIX="VERIFICATION_CODE_";
    private static final Long VERIFICATION_CODE_TIMEOUT=60L;
    private static final String VERIFICATION_CODE_TEMPLATE_CODE="100001";

    @Autowired
    private SMSUtil smsUtil;
    @Autowired
    private RedisUtil redisUtil;
    @Override
    public void sendVerificationCode(String phoneNumber) {
        //1.校验手机号
        if(!RegexUtil.checkMobile(phoneNumber)){
            throw new ServiceException(ServiceErrorCodeConstants.PHONE_NUMBER_ERROR);
        }

        //2.生成随机验证码(Hutool验证码工具类)
        String code= CaptchaUtil.getCaptcha(4);

        //3.发送验证码
        // 模版:您的验证码为${code}。尊敬的客户，以上验证码${min}分钟内有效
        Map<String,String> map=new HashMap<>();
        map.put("code",code);
        map.put("min","5");
        smsUtil.sendMessage(VERIFICATION_CODE_TEMPLATE_CODE
                , phoneNumber
                , JacksonUtil.writeValueAsString(map));

        //4.缓存验证码
        redisUtil.set(VERIFICATION_CODE_PREFIX+phoneNumber,code,VERIFICATION_CODE_TIMEOUT);

    }

    @Override
    public String getVerificationCode(String phoneNumber) {
        //1.校验手机号
        if(!RegexUtil.checkMobile(phoneNumber)){
            throw new ServiceException(ServiceErrorCodeConstants.PHONE_NUMBER_ERROR);
        }
        return redisUtil.get(VERIFICATION_CODE_PREFIX+phoneNumber);


    }
}

