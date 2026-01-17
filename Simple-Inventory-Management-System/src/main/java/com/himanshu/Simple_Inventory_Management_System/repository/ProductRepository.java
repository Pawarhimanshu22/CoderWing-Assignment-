package com.himanshu.Simple_Inventory_Management_System.repository;

import com.himanshu.Simple_Inventory_Management_System.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Products, UUID> {
}
