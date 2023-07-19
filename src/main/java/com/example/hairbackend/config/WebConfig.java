package com.example.hairbackend.config;

import com.example.hairbackend.config.common.WhiteListIpFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public FilterRegistrationBean<WhiteListIpFilter> ipFilterRegistrationBean() {
        FilterRegistrationBean<WhiteListIpFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new WhiteListIpFilter());
        registrationBean.addUrlPatterns("/sendAdvertisement");
        return registrationBean;
    }
}