package com.ECom.grocery.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "grocery_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroceryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    private String category;

    @Column(nullable = false, scale = 2)
    private BigDecimal price;

    @Min(0)
    private Integer quantity;

    @ManyToMany(mappedBy = "items")
    @JsonBackReference // Prevent recursion from Order side
    @ToString.Exclude
    private Set<Order> orders = new HashSet<>();
}
