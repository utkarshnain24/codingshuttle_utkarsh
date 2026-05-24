package com.codingshuttle.utkarsh.module1Introduction;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("request")
    PaymentService paymentService() {
       return new PaymentService();
    }

}

