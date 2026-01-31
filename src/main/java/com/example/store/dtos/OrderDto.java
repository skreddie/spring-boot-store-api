package com.example.store.dtos;


import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class OrderDto {
    private Long id;
    private String status;
    private LocalTime createdAt;
    private List<OrderItemDto> items;
    private BigDecimal totalPrice;
}

