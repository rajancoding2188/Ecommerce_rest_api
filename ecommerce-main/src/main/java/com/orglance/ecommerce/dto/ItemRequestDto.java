package com.orglance.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Set;
@Data
public class ItemRequestDto
{

    @NotBlank
    private String name;

    @NotNull
    private Double price;

    private Integer stock;

    // Category ke sirf IDs aayenge
    private Set<Long> categoryIds;
}
