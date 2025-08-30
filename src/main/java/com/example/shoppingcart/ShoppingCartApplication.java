package com.example.shoppingcart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(info = @Info(title = "Shopping Cart Application",
                                version = "1.0.0",
                                description = "Service for managing user shopping carts.",
                                contact = @Contact(name = "David Kvesić",
                                                   email = "david.kvesic99@gmail.com",
                                                   url = "https://github.com/kvesss/shopping-cart")),       // TODO check this
                   externalDocs = @ExternalDocumentation(
                     description = "Project guide",
                     url = "https://github.com/kvesss/shopping-cart"))
@EnableFeignClients
@EnableCaching
@SpringBootApplication
public class ShoppingCartApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShoppingCartApplication.class, args);
    }

}
