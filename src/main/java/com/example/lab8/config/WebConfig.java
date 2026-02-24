package com.example.lab8.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration // 👉 File cấu hình Spring MVC
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    AuthInterceptor authInterceptor; // bài 5 – chặn login

    @Autowired
    LogInterceptor logInterceptor;   // bài 6 – ghi log

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        // 👉 Interceptor ghi log (bài 6)
        // 👉 Áp dụng cho TẤT CẢ request
        registry.addInterceptor(logInterceptor)
                .addPathPatterns("/**");

        // 👉 Interceptor xác thực (bài 5)
        // 👉 Chỉ chặn /home
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/home/**")
                .excludePathPatterns(
                        "/login",
                        "/logout",
                        "/css/**",
                        "/js/**"
                );
    }
}
