package com.ECom.grocery.service;

import com.ECom.grocery.dto.CreateOrderRequest;
import com.ECom.grocery.dto.OrderDto;
import com.ECom.grocery.Entities.Customer;
import com.ECom.grocery.Entities.GroceryItem;
import com.ECom.grocery.Entities.Order;
import com.ECom.grocery.exception.ResourceNotFoundException;
import com.ECom.grocery.repository.CustomerRepository;
import com.ECom.grocery.repository.GroceryItemRepository;
import com.ECom.grocery.repository.OrderRepository;
import com.ECom.grocery.util.MapperUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final GroceryItemRepository itemRepository;

    @Override
    public OrderDto create(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + request.getCustomerId()));

        Set<GroceryItem> items = request.getItemIds().stream()
                .map(id -> itemRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + id)))
                .collect(Collectors.toSet());

        BigDecimal total = items.stream()
                .map(GroceryItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .customer(customer)
                .items(items)
                .orderDate(LocalDateTime.now())
                .totalPrice(total)
                .build();

        Order saved = orderRepository.save(order);
        return MapperUtil.toOrderDto(saved);
    }

    @Override
    public OrderDto getById(Long id) {
        return orderRepository.findById(id).map(MapperUtil::toOrderDto)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));
    }

    @Override
    public List<OrderDto> getAll() {
        return orderRepository.findAll().stream().map(MapperUtil::toOrderDto).collect(Collectors.toList());
    }

    @Override
    public OrderDto update(Long id, CreateOrderRequest request) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));

        // Update customer if changed
        if (!existing.getCustomer().getId().equals(request.getCustomerId())) {
            Customer customer = customerRepository.findById(request.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + request.getCustomerId()));
            existing.setCustomer(customer);
        }

        Set<GroceryItem> items = request.getItemIds().stream()
                .map(itemId -> itemRepository.findById(itemId)
                        .orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + itemId)))
                .collect(Collectors.toSet());

        existing.setItems(items);
        BigDecimal total = items.stream().map(GroceryItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        existing.setTotalPrice(total);

        Order saved = orderRepository.save(existing);
        return MapperUtil.toOrderDto(saved);
    }

    @Override
    public void delete(Long id) {
        if (!orderRepository.existsById(id)) throw new ResourceNotFoundException("Order not found with id " + id);
        orderRepository.deleteById(id);
    }
}
