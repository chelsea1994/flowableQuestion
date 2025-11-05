package org.example.bugdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public CustomBean customBean() {
        return new CustomBean();
    }
}

