package com.orglance.ecommerce.dto;

import lombok.Data;

import java.util.Set;
@Data
public class ItemResponseDto
{
    private Long id;
    private String name;
    private Double price;
    private Integer stock;

    // Readable data
    private Set<String> categories;
}
