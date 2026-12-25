package com.jp.ecom_proj.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jp.ecom_proj.model.Product;
import com.jp.ecom_proj.repo.ProductRepo;


@Service
public class ProductService {
  private final ProductRepo repo;

  ProductService(ProductRepo repo) {
    this.repo = repo;
  }

  public List<Product> getProducts() {
    return repo.findAll();
  }

  public Product getProductById(int productId) {
    return repo.findById(productId).orElse(null);
  }
  
}
