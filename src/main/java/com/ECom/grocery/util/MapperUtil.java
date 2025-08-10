package com.ECom.grocery.util;

import com.ECom.grocery.dto.*;
import com.ECom.grocery.Entities.*;

import java.util.stream.Collectors;

public class MapperUtil {

    public static Customer toCustomer(CustomerDto dto) {
        if (dto == null) return null;
        return Customer.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .build();
    }

    public static CustomerDto toCustomerDto(Customer e) {
        if (e == null) return null;
        return CustomerDto.builder()
                .id(e.getId())
                .name(e.getName())
                .email(e.getEmail())
                .address(e.getAddress())
                .phone(e.getPhone())
                .build();
    }

    public static GroceryItem toGroceryItem(GroceryItemDto dto) {
        if (dto == null) return null;
        return GroceryItem.builder()
                .id(dto.getId())
                .name(dto.getName())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .quantity(dto.getQuantity())
                .build();
    }

    public static GroceryItemDto toGroceryItemDto(GroceryItem e) {
        if (e == null) return null;
        return GroceryItemDto.builder()
                .id(e.getId())
                .name(e.getName())
                .category(e.getCategory())
                .price(e.getPrice())
                .quantity(e.getQuantity())
                .build();
    }

    public static OrderDto toOrderDto(Order o) {
        if (o == null) return null;
        return OrderDto.builder()
                .id(o.getId())
                .customerId(o.getCustomer().getId())
                .itemIds(o.getItems().stream().map(GroceryItem::getId).collect(Collectors.toList()))
                .orderDate(o.getOrderDate())
                .totalPrice(o.getTotalPrice())
                .build();
    }
}
