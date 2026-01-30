package com.orglance.ecommerce.service;

import com.orglance.ecommerce.dto.CategoryRequestDto;
import com.orglance.ecommerce.dto.CategoryResponseDto;
import com.orglance.ecommerce.entity.Category;
import com.orglance.ecommerce.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService
{
@Autowired
    private  CategoryRepository categoryRepository;
    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto dto) {

        Category category = new Category();
        category.setName(dto.getName());

        if (dto.getParentId() != null) {
            Category parent = categoryRepository.findById(dto.getParentId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Parent category not found"));
            category.setParent(parent);
        }

        Category saved = categoryRepository.save(category);

        return mapToDto(saved);
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDto getCategoryById(Long id)
    {
        Category category = categoryRepository.findById(id).orElseThrow(() ->
                        new IllegalArgumentException("Category not found with id: " + id));
        return mapToDto(category);
    }

    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto)
    {
        Category category = categoryRepository.findById(id).orElseThrow(() ->
                            new IllegalArgumentException("Category not found with id: " + id));
              category.setName(dto.getName());
        if (dto.getParentId() != null) {
            Category parent = categoryRepository.findById(dto.getParentId())
                    .orElseThrow(() -> new IllegalArgumentException("Parent category not found"));
            category.setParent(parent);
        }
        else
        {
            category.setParent(null);
        }
        return mapToDto(categoryRepository.save(category));
    }
    @Override
    public void deleteCategory(Long id)
    {
        Category category = categoryRepository.findById(id).orElseThrow(()->
                        new IllegalArgumentException("Category not found with id: " + id));

        if (category.getChildren() != null && !category.getChildren().isEmpty())
        {
            throw new IllegalStateException("Cannot delete category because child categories exist");
        }
        categoryRepository.delete(category);
    }
    //Mapper
    private CategoryResponseDto mapToDto(Category category) {

        CategoryResponseDto dto = new CategoryResponseDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setParentId(category.getParent() != null ? category.getParent().getId() : null);
        return dto;
    }
}

