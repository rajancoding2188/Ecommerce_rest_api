package com.orglance.ecommerce.service;

import com.orglance.ecommerce.dto.ItemRequestDto;
import com.orglance.ecommerce.dto.ItemResponseDto;
import com.orglance.ecommerce.entity.Item;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ItemService
{
     //Item createItem(Item item);

     ItemResponseDto createItem(ItemRequestDto dto);

     List<ItemResponseDto> getAllItems();
  //  Item updateItem(Long id, Item item);
    ItemResponseDto updateItem(Long id, ItemRequestDto dto);
    void deleteItem(Long id);
    ResponseEntity<ItemResponseDto> getItemById(Long id);

}
