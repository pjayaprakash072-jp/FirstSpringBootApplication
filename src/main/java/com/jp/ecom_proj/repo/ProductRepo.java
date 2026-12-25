package com.jp.ecom_proj.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jp.ecom_proj.model.Product;

public interface ProductRepo extends JpaRepository<Product,Integer> {
  
}
