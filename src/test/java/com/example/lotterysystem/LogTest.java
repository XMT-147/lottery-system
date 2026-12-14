package com.example.lotterysystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/4/26 20:16
 */
@SpringBootTest

public class LogTest {
    private final static Logger logger =LoggerFactory.getLogger(LogTest.class);
    @Test
    void logTest(){
        System.out.println("Hello World");
        logger.info("Hello World");
    }
}

