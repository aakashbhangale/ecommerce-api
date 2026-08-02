package com.aakash.ecommerce.ecommerce_api.dto;

import java.util.List;

public class OrderRequest {
    private List<CartItemRequest> items; // reuse your CartItemRequest

    public List<CartItemRequest> getItems() {
        return items;
    }

    public void setItems(List<CartItemRequest> items) {
        this.items = items;
    }
}

