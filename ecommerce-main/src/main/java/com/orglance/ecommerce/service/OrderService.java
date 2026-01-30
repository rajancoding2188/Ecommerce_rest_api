package com.orglance.ecommerce.service;

import com.orglance.ecommerce.dto.OrderRequestDto;
import com.orglance.ecommerce.dto.OrderResponseDto;

import java.util.List;

public interface OrderService {

    OrderResponseDto createOrder(OrderRequestDto dto);
    OrderResponseDto getOrderById(Long id);
    List<OrderResponseDto> getAllOrders();
    OrderResponseDto cancelOrder(Long id);
    void deleteOrder(Long id);


}
