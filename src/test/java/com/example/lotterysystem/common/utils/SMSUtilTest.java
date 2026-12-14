package com.example.lotterysystem.common.utils;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class SMSUtilTest {

    @Autowired
    private SMSUtil smsUtil;
    @Test
    void sendMessage() {
        smsUtil.sendMessage(
                "100001",
                "19978904064",
                "{\"code\":\"1234\",\"min\":\"5\"}"
        );
    }
}