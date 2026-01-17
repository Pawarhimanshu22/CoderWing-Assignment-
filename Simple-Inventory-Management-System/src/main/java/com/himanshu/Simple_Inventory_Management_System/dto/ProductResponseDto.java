package com.himanshu.Simple_Inventory_Management_System.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {
    private UUID uuid;
    private String name;
    private String description;
    private int quantity;
    private BigDecimal price;
    private String category;
    private String barcode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

