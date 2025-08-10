package com.ECom.grocery.service;

import com.ECom.grocery.dto.GroceryItemDto;
import java.util.List;

public interface GroceryItemService {
    GroceryItemDto create(GroceryItemDto dto);
    GroceryItemDto update(Long id, GroceryItemDto dto);
    GroceryItemDto getById(Long id);
    List<GroceryItemDto> getAll();
    void delete(Long id);
}
