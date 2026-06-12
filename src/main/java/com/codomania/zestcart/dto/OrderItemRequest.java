package com.codomania.zestcart.dto;

import lombok.Data;

@Data
public class OrderItemRequest {

    private Long groceryItemId;
    private Integer quantity;

}
