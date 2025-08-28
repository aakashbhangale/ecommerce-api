package com.aakash.ecommerce.ecommerce_api.dto;

import java.util.List;

// For add/remove item
public class CartItemRequest {
    private Integer productId;
    private int quantity;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}



