package com.example.shoppingcart.config;

import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import com.example.shoppingcart.service.ShoppingCartService;

@TestConfiguration
public class ShoppingCartControllerTestConfig {

    @Bean
    public ShoppingCartService shoppingCartService() {
        return Mockito.mock(ShoppingCartService.class);
    }

}
