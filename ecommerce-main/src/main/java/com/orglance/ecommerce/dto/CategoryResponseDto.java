package com.orglance.ecommerce.dto;

import lombok.Data;

@Data
public class CategoryResponseDto
{
    private Long id;
    private String name;
    private Long parentId;

}
