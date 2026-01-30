package com.orglance.ecommerce.service;

import com.orglance.ecommerce.dto.OrderItemResponseDto;
import com.orglance.ecommerce.dto.OrderRequestDto;
import com.orglance.ecommerce.dto.OrderResponseDto;
import com.orglance.ecommerce.entity.Item;
import com.orglance.ecommerce.entity.Order;
import com.orglance.ecommerce.entity.OrderItem;
import com.orglance.ecommerce.entity.OrderStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImple implements OrderService
{
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public OrderResponseDto createOrder(OrderRequestDto dto)
    {
        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        List<OrderItem> orderItems = dto.getItems().stream().map(req ->
        {
            Item item = entityManager.find(Item.class, req.getItemId());
            if (item == null) {
                throw new IllegalArgumentException("Item not found with id: " + req.getItemId());
            }

            if (item.getStock() < req.getQuantity())
            {
                throw new IllegalStateException("Insufficient stock for item: " + item.getName());
            }

            item.setStock(item.getStock() - req.getQuantity());

            OrderItem orderItem = new OrderItem();
            orderItem.setItem(item);
            orderItem.setOrder(order);  // Set the back-reference to order
            orderItem.setQuantity(req.getQuantity());
            orderItem.setPrice(item.getPrice());
            return orderItem;

        }).collect(Collectors.toList());

        double total = orderItems.stream()
                .mapToDouble(oi -> oi.getPrice() * oi.getQuantity())
                .sum();

        order.setTotalAmount(total);
        order.setOrderItems(orderItems);
        entityManager.persist(order);
        return mapToResponse(order);
    }
    @Override
    public OrderResponseDto getOrderById(Long id)
    {
        Order order = entityManager.find(Order.class, id);
        if (order == null) {
            throw new IllegalArgumentException("Order not found with id: " + id);
        }
        return mapToResponse(order);
    }

    @Override
    public List<OrderResponseDto> getAllOrders() {
        return entityManager.createQuery("SELECT o FROM Order o", Order.class)
                .getResultList()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponseDto cancelOrder(Long id)
    {
        Order order = entityManager.find(Order.class, id);
        if (order == null) {
            throw new IllegalArgumentException("Order not found with id: " + id);
        }
        order.setStatus(OrderStatus.CANCELLED);
        return mapToResponse(order);
    }

    @Override
    public void deleteOrder(Long id)
    {
        Order order = entityManager.find(Order.class, id);
        if (order == null) {
            throw new IllegalArgumentException("Order not found with id: " + id);
        }
        entityManager.remove(order);
    }
    private OrderResponseDto mapToResponse(Order order) {
        OrderResponseDto response = new OrderResponseDto();
        response.setOrderId(order.getId());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus().name());
        response.setCreatedAt(order.getCreatedAt());
        
        List<OrderItemResponseDto> itemDtos = order.getOrderItems().stream()
                .map(orderItem -> {
                    OrderItemResponseDto itemDto = new OrderItemResponseDto();
                    itemDto.setItemName(orderItem.getItem().getName());
                    itemDto.setQuantity(orderItem.getQuantity());
                    itemDto.setPrice(orderItem.getPrice());
                    return itemDto;
                })
                .collect(Collectors.toList());
                
        response.setItems(itemDtos);
        return response;
    }
}
