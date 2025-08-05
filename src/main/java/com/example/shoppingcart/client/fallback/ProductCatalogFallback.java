package com.example.shoppingcart.client.fallback;

import org.springframework.stereotype.Component;

import com.example.shoppingcart.client.ProductCatalogClient;
import com.example.shoppingcart.client.dto.ProductDto;

@Component
public class ProductCatalogFallback implements ProductCatalogClient {

    @Override
    public ProductDto getProduct(final String id) {     // Mock
        return new ProductDto(id, "Magenta M", "Best subscription in the universe");
    }

}
