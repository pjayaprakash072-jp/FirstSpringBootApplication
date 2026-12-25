package com.jp.ecom_proj.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jp.ecom_proj.model.Product;
import com.jp.ecom_proj.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {
  
  private final ProductService service;

  ProductController(ProductService service) {
    this.service = service;
  }

  @GetMapping("/")
  public String home(){
    return "Welcome to E-com!";
  }

  @GetMapping("/products")
  public List<Product> getProducts(){
    return service.getProducts();
  }

  @GetMapping("/products/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable int id){
    Product product = service.getProductById(id);

    if(product != null) {
      return new ResponseEntity<>(product,HttpStatus.OK);
    }
    else return new ResponseEntity<>(HttpStatus.NOT_FOUND);

  }
}
