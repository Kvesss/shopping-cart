package com.example.shoppingcart.mapper;

import com.example.shoppingcart.dto.ShoppingCartDto;
import com.example.shoppingcart.model.ShoppingCart;

public class ShoppingCartMapper {

    private ShoppingCartMapper() {
    }

    public static ShoppingCartDto toShoppingCartDto(ShoppingCart shoppingCart) {
        return new ShoppingCartDto(shoppingCart.getUserId(),
                                   shoppingCart.getItemList()
                                               .stream()
                                               .map(CartItemMapper::toCartItemDto)
                                               .toList(),
                                   shoppingCart.getCreatedAt(),
                                   shoppingCart.getUpdatedAt());
    }

    public static ShoppingCart toShoppingCart(ShoppingCartDto shoppingCartDto) {
        return new ShoppingCart(shoppingCartDto.userId(),
                                shoppingCartDto.itemList()
                                               .stream()
                                               .map(CartItemMapper::toCartItem)
                                               .toList(),
                                shoppingCartDto.createdAt(),
                                shoppingCartDto.updatedAt());
    }
}
