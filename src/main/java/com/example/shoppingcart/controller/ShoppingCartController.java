package com.example.shoppingcart.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.shoppingcart.dto.CartItemDto;
import com.example.shoppingcart.dto.OfferStatsDto;
import com.example.shoppingcart.dto.ShoppingCartDto;
import com.example.shoppingcart.service.ShoppingCartService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/${api.version}/cart")
@Tag(name = "Shopping Cart REST API", description = "REST Controller for all API endpoints for Shopping Carts")
public class ShoppingCartController {

    private final ShoppingCartService cartService;

    public ShoppingCartController(final ShoppingCartService cartService) {
        this.cartService = cartService;
    }

    @Operation(summary = "Get shopping cart by user ID")
    @ApiResponse(responseCode = "200", description = "Cart found")
    @ApiResponse(responseCode = "404", description = "Cart not found")  // TODO implement more detailed exception handling
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @GetMapping("/{userId}")
    public ResponseEntity<ShoppingCartDto> getCart(@PathVariable String userId) {
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @Operation(summary = "Add item to the cart")
    @ApiResponse(responseCode = "201", description = "Item added")
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @PostMapping("/{userId}/items")
    public ResponseEntity<ShoppingCartDto> addItem(@PathVariable String userId, @Valid @RequestBody CartItemDto item) {
        return ResponseEntity.ok(cartService.addItem(userId, item));
    }

    @Operation(summary = "Remove item from the cart")
    @ApiResponse(responseCode = "200", description = "Item removed")
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @DeleteMapping("/{userId}/items/{productId}")
    public ResponseEntity<ShoppingCartDto> removeItem(@PathVariable String userId, @PathVariable String productId) {
        return ResponseEntity.ok(cartService.removeItem(userId, productId));
    }

    @Operation(summary = "Remove item from the cart")
    @ApiResponse(responseCode = "204", description = "Cart evicted")
    @ApiResponse(responseCode = "404", description = "Cart was not found")
    @ApiResponse(responseCode = "500", description = "Internal Server Error")
    @DeleteMapping("/{userId}/evict")
    public ResponseEntity<HttpStatus> evictCart(@PathVariable String userId) {
        if (this.cartService.evictCart(userId)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/offers/stats")
    public ResponseEntity<OfferStatsDto> getStats(@RequestParam String productId, @RequestParam String action, @RequestParam Integer days) {
        return ResponseEntity.ok(this.cartService.getStats(productId, action, days));
    }


}
