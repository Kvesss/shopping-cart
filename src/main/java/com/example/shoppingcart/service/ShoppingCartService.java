package com.example.shoppingcart.service;

import com.example.shoppingcart.dto.CartItemDto;
import com.example.shoppingcart.dto.OfferStatsDto;
import com.example.shoppingcart.dto.ShoppingCartDto;

public interface ShoppingCartService {

    OfferStatsDto getStats(String productId, String action, Integer days);

    ShoppingCartDto getCart(String userId);

    ShoppingCartDto addItem(String userId, CartItemDto cartItemDto);

    ShoppingCartDto removeItem(String userId, String productId);

    boolean evictCart(String userId);
}
