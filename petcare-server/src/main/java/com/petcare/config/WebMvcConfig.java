package com.petcare.config;

import com.petcare.interceptor.AppAuthInterceptor;
import com.petcare.interceptor.JwtAuthInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Resource
    private JwtAuthInterceptor jwtAuthInterceptor;
    @Resource
    private AppAuthInterceptor appAuthInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtAuthInterceptor)
                .addPathPatterns("/api/admin/**")
                .excludePathPatterns(
                        "/api/admin/auth/login",   // 登录接口必须放行
                        "/error",                   // 异常转发页，否则二次拦截
                        "/actuator/**");
        registry.addInterceptor(appAuthInterceptor)
                .addPathPatterns("/api/app/**")
                .excludePathPatterns(
                        "/api/app/auth/login",
                        "/api/app/categories",
                        "/api/app/items/**"
                );
    }
}
