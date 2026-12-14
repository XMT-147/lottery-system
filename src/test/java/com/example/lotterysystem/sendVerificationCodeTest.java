package com.example.lotterysystem;

import com.example.lotterysystem.service.VerificationCodeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/1 21:38
 */
@SpringBootTest
public class sendVerificationCodeTest {
    @Autowired
    private VerificationCodeService verificationCodeService;
    @Test
    void testsend(){
        verificationCodeService.sendVerificationCode("19978904064");
        System.out.println(
                verificationCodeService.getVerificationCode("19978904064"));

    }
}

