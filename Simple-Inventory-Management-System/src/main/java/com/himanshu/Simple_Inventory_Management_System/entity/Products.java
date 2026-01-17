package com.himanshu.Simple_Inventory_Management_System.entity;

import com.himanshu.Simple_Inventory_Management_System.servise.ProductService;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "Products_Table")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Products {

    @Id
    @GeneratedValue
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

