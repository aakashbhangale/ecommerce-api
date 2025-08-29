package com.aakash.ecommerce.ecommerce_api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


import java.util.List;

// For add/remove item
public class CartItemRequest {
    @NotNull(message = "Product ID cannot be null")
    private Integer productId;
    @Min(value = 1, message = "Quantity must be at least 1")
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



