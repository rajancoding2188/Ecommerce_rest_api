package com.orglance.ecommerce.repository;

import com.orglance.ecommerce.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long>
{
    List<Item> findByNameContainingIgnoreCase(String name);

    List<Item> findByPriceBetween(Double min, Double max);
}
