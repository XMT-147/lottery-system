package com.example.lotterysystem.dao.mapper;

import com.example.lotterysystem.dao.dataobject.Encrypt;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    void countByMail() {
        int count =userMapper.countByMail("123@qq.com");
        System.out.println("mailCount="+count);
    }

    @Test
    void countByPhone() {
        int count = userMapper.countByPhone(new Encrypt("19978924854"));
        System.out.println("phoneCount="+count);
    }
}