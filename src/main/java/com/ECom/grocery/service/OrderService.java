package com.ECom.grocery.service;

import com.ECom.grocery.dto.CreateOrderRequest;
import com.ECom.grocery.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto create(CreateOrderRequest request);
    OrderDto getById(Long id);
    List<OrderDto> getAll();
    OrderDto update(Long id, CreateOrderRequest request);
    void delete(Long id);
}
