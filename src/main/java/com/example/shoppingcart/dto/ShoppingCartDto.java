package com.example.shoppingcart.dto;

import java.time.Instant;
import java.util.List;

public record ShoppingCartDto(String userId, List<CartItemDto> itemList, Instant createdAt, Instant updatedAt) {}

