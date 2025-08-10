package com.ECom.grocery.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroceryItemDto {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY) // To avoid id field from swagger Request models like POST, PUT, But still available in Response
    private Long id;

    @NotBlank
    private String name;

    private String category;

    @Min(0)
    private BigDecimal price;

    @Min(0)
    private Integer quantity;
}
