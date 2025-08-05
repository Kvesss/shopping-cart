package com.example.shoppingcart.mapper;

import com.example.shoppingcart.dto.CartItemDto;
import com.example.shoppingcart.model.CartItem;

public class CartItemMapper {

    private CartItemMapper() {
    }

    public static CartItemDto toCartItemDto(CartItem cartItem) {
        return new CartItemDto(cartItem.getProductId(), cartItem.getAction(), cartItem.getPrice());
    }

    public static CartItem toCartItem(CartItemDto cartItemDto) {
        return new CartItem(cartItemDto.productId(), cartItemDto.action(), cartItemDto.price());
    }
}
