package com.example.lotterysystem;

import com.example.lotterysystem.common.utils.MailUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/12 22:31
 */
@SpringBootTest
public class MailUtilTest {

    @Autowired
    private MailUtil mailUtil;
    @Test
    void sendsampleMail(){
        mailUtil.sendSampleMail("3190440042@qq.com","标题","正文");
    }
}

