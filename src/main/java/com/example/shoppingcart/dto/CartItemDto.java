package com.example.shoppingcart.dto;

import com.example.shoppingcart.model.price.Price;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CartItemDto(

  @NotBlank(message = "Product ID cannot be blank")
  String productId,

  @Pattern(regexp = "ADD|DELETE|MODIFY", message = "Action must be ADD, DELETE or MODIFY")  // TODO Switch to Enum for type safety?
  @NotBlank(message = "Action cannot be blank")
  String action,

  @Valid
  Price price) {}
