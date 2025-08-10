package com.ECom.grocery.controller;

import com.ECom.grocery.dto.GroceryItemDto;
import com.ECom.grocery.service.GroceryItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class GroceryItemController {
    private final GroceryItemService service;

    @PostMapping
    public ResponseEntity<GroceryItemDto> create(@Valid @RequestBody GroceryItemDto dto) {
        GroceryItemDto created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/items/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroceryItemDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<GroceryItemDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroceryItemDto> update(@PathVariable Long id, @Valid @RequestBody GroceryItemDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
