package com.ECom.grocery.dto;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDto {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY) // To avoid id field from swagger Request models like POST, PUT, But still available in Response
    private Long id;
    private Long customerId;
    private List<Long> itemIds;
    private LocalDateTime orderDate;
    private BigDecimal totalPrice;
}