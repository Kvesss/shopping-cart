package com.example.shoppingcart.dto;

public record OfferStatsDto(
  String productId,
  String action,
  long count
) {}
