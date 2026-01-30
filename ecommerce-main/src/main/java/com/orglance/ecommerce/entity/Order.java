package com.orglance.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "orders")
public class Order
{
       @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private Double totalAmount;
        @Enumerated(EnumType.STRING)
        private OrderStatus status;
        private LocalDateTime createdAt;
        @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<OrderItem> orderItems;

}
