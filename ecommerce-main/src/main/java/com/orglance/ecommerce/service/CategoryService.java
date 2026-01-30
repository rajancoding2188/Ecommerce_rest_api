package com.orglance.ecommerce.service;

import com.orglance.ecommerce.dto.CategoryRequestDto;
import com.orglance.ecommerce.dto.CategoryResponseDto;

import java.util.List;

public interface CategoryService
{
    CategoryResponseDto createCategory(CategoryRequestDto dto);

    List<CategoryResponseDto> getAllCategories();

    CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto);

    CategoryResponseDto getCategoryById(Long id);

    void deleteCategory(Long id);

}
