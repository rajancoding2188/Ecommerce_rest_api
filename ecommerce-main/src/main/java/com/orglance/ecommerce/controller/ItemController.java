package com.orglance.ecommerce.controller;

import com.orglance.ecommerce.dto.ItemRequestDto;
import com.orglance.ecommerce.dto.ItemResponseDto;
import com.orglance.ecommerce.entity.Item;
import com.orglance.ecommerce.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController
{
    @Autowired
    private ItemService itemService;
    @PostMapping
    public ResponseEntity<ItemResponseDto> create(@Valid @RequestBody ItemRequestDto dto)
    {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(itemService.createItem(dto));
    }
    @GetMapping
    public ResponseEntity<List<ItemResponseDto>> getAll()
    {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<ItemResponseDto> getById(@PathVariable Long itemId)
    {
        return itemService.getItemById(itemId);
    }
    @PutMapping("/{itemId}")
    public ResponseEntity<ItemResponseDto> update(@PathVariable Long itemId,@Valid @RequestBody ItemRequestDto dto)
    {
        ItemResponseDto updated = itemService.updateItem(itemId, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> delete(@PathVariable Long itemId)
    {
        itemService.deleteItem(itemId);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

}
