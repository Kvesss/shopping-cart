package com.example.shoppingcart.model;

import com.example.shoppingcart.model.price.Price;

public class CartItem {

    private String productId;

    private String action;

    private Price price;

    public CartItem(final String productId, final String action, final Price price) {
        this.productId = productId;
        this.action = action;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public String getAction() {
        return action;
    }

    public Price getPrice() {
        return price;
    }

    public void setProductId(final String productId) {
        this.productId = productId;
    }

    public void setAction(final String action) {
        this.action = action;
    }

    public void setPrice(final Price price) {
        this.price = price;
    }

}
