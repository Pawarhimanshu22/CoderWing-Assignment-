package com.himanshu.Simple_Inventory_Management_System.servise;

import com.himanshu.Simple_Inventory_Management_System.dto.ProductRequestDto;
import com.himanshu.Simple_Inventory_Management_System.dto.ProductResponseDto;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    ProductResponseDto addProduct(ProductRequestDto productRequestDto);

    ProductResponseDto updateQuantity(UUID uuid, int quantity);

    void deleteProduct(UUID uuid);

    List<ProductResponseDto> getAllProducts();
}
