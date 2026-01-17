package com.himanshu.Simple_Inventory_Management_System.controller;

import com.himanshu.Simple_Inventory_Management_System.dto.ProductRequestDto;
import com.himanshu.Simple_Inventory_Management_System.dto.ProductResponseDto;
import com.himanshu.Simple_Inventory_Management_System.servise.ProductService;
import com.himanshu.Simple_Inventory_Management_System.servise.impl.ProductServiceImplementation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    //  Add new product
    @PostMapping
    public ResponseEntity<ProductResponseDto> addProduct(@RequestBody ProductRequestDto productRequestDto)
    {
        ProductResponseDto response = productService.addProduct(productRequestDto);
        return ResponseEntity.ok(response);
    }

    //  Update product quantity
    @PutMapping("/{uuid}/quantity")
    public ResponseEntity<ProductResponseDto> updateQuantity(
            @PathVariable UUID uuid,
            @RequestParam int quantity
    ) {
        ProductResponseDto response = productService.updateQuantity(uuid, quantity);
        return ResponseEntity.ok(response);
    }

    // Delete product
    @DeleteMapping("/{uuid}")
    public ResponseEntity<String> deleteProduct(@PathVariable UUID uuid) {
        productService.deleteProduct(uuid);
        return ResponseEntity.ok("Product deleted successfully!");
    }

    //  Get all products
    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        List<ProductResponseDto> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }


}
