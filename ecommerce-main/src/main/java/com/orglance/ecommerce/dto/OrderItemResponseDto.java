package com.orglance.ecommerce.dto;

import lombok.Data;

@Data
public class OrderItemResponseDto
{
    private String itemName;
    private Integer quantity;
    private Double price;
}
