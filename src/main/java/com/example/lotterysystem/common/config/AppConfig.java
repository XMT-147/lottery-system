package com.example.lotterysystem.common.config;

import com.example.lotterysystem.common.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;
import java.util.List;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/5/3 21:31
 */
@Configuration
public class AppConfig implements WebMvcConfigurer {
    //写在这里的路径，不用登录就能访问
    //没写在这里的，必须登录才能访问！
    @Autowired
    private LoginInterceptor loginInterceptor;
    private final List<String> excludes= Arrays.asList(
            "/**/*.html",     // 放行所有目录下的 .html 文件
            "/css/**",
            "/js/**",
            "/pic/**",
            "/*.jpg",
            "/*.png",
            "/favicon.ico",
            "/**/login",
            "/register",
            "/verification-code/send",
            "/activity-detail/find",
            "/winning-records/show"






    );
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(excludes);
    }
}

