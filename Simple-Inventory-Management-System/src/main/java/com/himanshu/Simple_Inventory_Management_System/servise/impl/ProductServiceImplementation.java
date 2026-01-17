package com.himanshu.Simple_Inventory_Management_System.servise.impl;

import com.himanshu.Simple_Inventory_Management_System.dto.ProductRequestDto;
import com.himanshu.Simple_Inventory_Management_System.dto.ProductResponseDto;
import com.himanshu.Simple_Inventory_Management_System.entity.Products;
import com.himanshu.Simple_Inventory_Management_System.repository.ProductRepository;
import com.himanshu.Simple_Inventory_Management_System.servise.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService {

    private final ProductRepository productRepository;


    @Override
    public ProductResponseDto addProduct(ProductRequestDto dto) {
        Products product = Products.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .quantity(dto.getQuantity())
                .price(dto.getPrice())
                .category(dto.getCategory())
                .barcode(dto.getBarcode())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Products saved = productRepository.save(product);
        return toResponse(saved);
    }

    @Override
    public ProductResponseDto updateQuantity(UUID uuid, int quantity) {
        Products product = productRepository
                .findById(uuid)
                .orElseThrow(() -> new RuntimeException("Product not found!"));

        product.setQuantity(quantity);
        product.setUpdatedAt(LocalDateTime.now());

        Products saved = productRepository.save(product);
        return toResponse(saved);
    }

    @Override
    public void deleteProduct(UUID uuid) {
        productRepository.deleteById(uuid);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ProductResponseDto toResponse(Products p) {
        return ProductResponseDto.builder()
                .uuid(p.getUuid())
                .name(p.getName())
                .description(p.getDescription())
                .quantity(p.getQuantity())
                .price(p.getPrice())
                .category(p.getCategory())
                .barcode(p.getBarcode())
                .createdAt(p.getCreatedAt())
                .updatedAt(p.getUpdatedAt())
                .build();
    }
}
