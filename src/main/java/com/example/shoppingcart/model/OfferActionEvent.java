package com.example.shoppingcart.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("offer_event")
public class OfferActionEvent {

    @Id
    private String id;

    private String productId;

    private String action;

    private String cartId;

    private Instant timestamp;

    public OfferActionEvent(final String productId, final String action, final String cartId, final Instant timestamp) {
        this.productId = productId;
        this.action = action;
        this.cartId = cartId;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getProductId() {
        return productId;
    }

    public String getAction() {
        return action;
    }

    public String getCartId() {
        return cartId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public void setProductId(final String productId) {
        this.productId = productId;
    }

    public void setAction(final String action) {
        this.action = action;
    }

    public void setCartId(final String cartId) {
        this.cartId = cartId;
    }

    public void setTimestamp(final Instant timestamp) {
        this.timestamp = timestamp;
    }

}
