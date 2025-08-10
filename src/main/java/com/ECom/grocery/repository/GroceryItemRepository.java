package com.ECom.grocery.repository;

import com.ECom.grocery.Entities.GroceryItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroceryItemRepository extends JpaRepository<GroceryItem, Long> { }
