package com.ECom.grocery.service;

import com.ECom.grocery.dto.GroceryItemDto;
import com.ECom.grocery.Entities.GroceryItem;
import com.ECom.grocery.exception.ResourceNotFoundException;
import com.ECom.grocery.repository.GroceryItemRepository;
import com.ECom.grocery.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class GroceryItemServiceImpl implements GroceryItemService {

    private final GroceryItemRepository repository;

    @Override
    public GroceryItemDto create(GroceryItemDto dto) {
        GroceryItem saved = repository.save(MapperUtil.toGroceryItem(dto));
        return MapperUtil.toGroceryItemDto(saved);
    }

    @Override
    public GroceryItemDto update(Long id, GroceryItemDto dto) {
        GroceryItem existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + id));
        existing.setName(dto.getName());
        existing.setCategory(dto.getCategory());
        existing.setPrice(dto.getPrice());
        existing.setQuantity(dto.getQuantity());
        GroceryItem saved = repository.save(existing);
        return MapperUtil.toGroceryItemDto(saved);
    }

    @Override
    public GroceryItemDto getById(Long id) {
        return repository.findById(id).map(MapperUtil::toGroceryItemDto)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + id));
    }

    @Override
    public List<GroceryItemDto> getAll() {
        return repository.findAll().stream().map(MapperUtil::toGroceryItemDto).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Item not found with id " + id);
        repository.deleteById(id);
    }
}
