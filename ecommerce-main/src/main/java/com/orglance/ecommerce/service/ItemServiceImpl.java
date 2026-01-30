package com.orglance.ecommerce.service;

import com.orglance.ecommerce.dto.ItemRequestDto;
import com.orglance.ecommerce.dto.ItemResponseDto;
import com.orglance.ecommerce.entity.Category;
import com.orglance.ecommerce.entity.Item;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Transactional
@Service
public  class ItemServiceImpl implements ItemService {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ItemResponseDto createItem(ItemRequestDto dto) {

        Item item = new Item();
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setStock(dto.getStock());

        if (dto.getCategoryIds() != null && !dto.getCategoryIds().isEmpty()) {

            Set<Category> categories = dto.getCategoryIds().stream()
                    .map(id -> {
                        Category category = entityManager.find(Category.class, id);
                        if (category == null) {
                            throw new IllegalArgumentException(
                                    "Category not found with id: " + id
                            );
                        }
                        return category;
                    })
                    .collect(Collectors.toSet());

            item.setCategories(categories);
        }

        entityManager.persist(item);
        return mapToResponse(item);
    }

    @Override
    public List<ItemResponseDto> getAllItems() {

        List<Item> items = entityManager
                .createQuery("SELECT i FROM Item i", Item.class)
                .getResultList();

        return items.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ItemResponseDto updateItem(Long id, ItemRequestDto dto)
    {

        Item item = entityManager.find(Item.class, id);
        if (item == null)
        {
            throw new IllegalArgumentException("Item not found with id: " + id);
        }
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setStock(dto.getStock());
        // categoryIds handling (if any)
        entityManager.merge(item);
        return mapToResponse(item);
    }
    @Override
    public void deleteItem(Long id)
    {
        Item item = entityManager.find(Item.class, id);

        if (item == null)
        {
            throw new IllegalArgumentException("Item not found with id: " + id);
        }
        entityManager.remove(item);
    }
    @Override
    public ResponseEntity<ItemResponseDto> getItemById(Long id) {
        Item item = entityManager.find(Item.class, id);
        return ResponseEntity.ok(mapToResponse(item));

    }
    private ItemResponseDto mapToResponse(Item item) {

        ItemResponseDto dto = new ItemResponseDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setPrice(item.getPrice());
        dto.setStock(item.getStock());

        if (item.getCategories() != null) {
            dto.setCategories(
                    item.getCategories().stream()
                            .map(Category::getName)
                            .collect(Collectors.toSet())
            );
        }
        return dto;
    }

}