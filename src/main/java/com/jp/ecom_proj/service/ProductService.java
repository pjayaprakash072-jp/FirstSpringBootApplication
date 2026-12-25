package com.jp.ecom_proj.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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

  public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
    product.setImageName(imageFile.getOriginalFilename());
    product.setImageType(imageFile.getContentType());
    product.setImageData(imageFile.getBytes());
    return repo.save(product);
  }

  public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
    product.setImageName(imageFile.getOriginalFilename());
    product.setImageType(imageFile.getContentType());
    product.setImageData(imageFile.getBytes());
    product.setId(id);
    return repo.save(product);
  }

  public void deleteProduct(int id) {
    repo.deleteById(id);
  }

  public List<Product> searchProducts(String keyword) {
    return repo.searchProducts(keyword);
  }
  
}
