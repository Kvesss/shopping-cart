package com.example.shoppingcart.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "shopping_cart")
public class ShoppingCart implements Serializable {

    @Id
    private String userId;
    private List<CartItem> itemList ;
    private Instant createdAt;
    private Instant updatedAt;

    public ShoppingCart() {
        this.itemList = new ArrayList<>();
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public ShoppingCart(final String userId, final List<CartItem> itemList, final Instant createdAt, final Instant updatedAt) {
        this.userId = userId;
        this.itemList = itemList;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getUserId() {
        return userId;
    }

    public List<CartItem> getItemList() {
        return itemList;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUserId(final String userId) {
        this.userId = userId;
    }

    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setItemList(final List<CartItem> itemList) {
        this.itemList = itemList;
    }

    public void addItem(final CartItem cartItem) {
        this.itemList.add(cartItem);
    }

    public void removeItem(final String cartItemId) {
        this.itemList.remove(cartItemId);
    }

}
