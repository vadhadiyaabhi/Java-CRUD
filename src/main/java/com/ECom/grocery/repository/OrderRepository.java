package com.ECom.grocery.repository;

import com.ECom.grocery.Entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> { }
