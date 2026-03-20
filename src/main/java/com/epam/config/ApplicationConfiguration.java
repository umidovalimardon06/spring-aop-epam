package com.epam.config;

import com.epam.aspects.SimpleAspect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan(basePackages = "com.epam")
public class ApplicationConfiguration {

    @Bean
    public SimpleAspect myAspect() {
        SimpleAspect aspect = new SimpleAspect();
        return aspect;
    }


}
