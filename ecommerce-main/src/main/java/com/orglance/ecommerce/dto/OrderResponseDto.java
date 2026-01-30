package com.orglance.ecommerce.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
public class OrderResponseDto
{
    private Long orderId;
    private Double totalAmount;
    private String status;
    private LocalDateTime createdAt;
    private List<OrderItemResponseDto> items;
}
