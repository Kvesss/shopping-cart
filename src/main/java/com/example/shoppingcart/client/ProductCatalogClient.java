package com.example.shoppingcart.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.shoppingcart.client.dto.ProductDto;
import com.example.shoppingcart.client.fallback.ProductCatalogFallback;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@CircuitBreaker(name = "productCatalog", fallbackMethod = "fallbackProduct")
@FeignClient(name = "product-catalog",
             url = "http://localhost:8081", // no service discovery, just a demo
             fallback = ProductCatalogFallback.class)
public interface ProductCatalogClient {

    @GetMapping("/api/v1/products/{id}")
    ProductDto getProduct(@PathVariable String id);

}
