package com.orglance.ecommerce.dto;

import lombok.Data;

@Data
public class CategoryRequestDto
{
        private String name;
        private Long parentId;

}
