package com.jp.ecom_proj.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jp.ecom_proj.model.Product;
import com.jp.ecom_proj.service.ProductService;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:5173")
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

  @PostMapping("/product")
  public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile){
    
    try {
      
      Product product1 = service.addProduct(product,imageFile);
      
      // return new ResponseEntity<>(product1, HttpStatus.OK);  OR
      return ResponseEntity.status(HttpStatus.OK).body(product1);
    } catch (Exception e) {
      return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }
  
  
  @PutMapping("/product/{id}")
  public ResponseEntity<String> updateProduct(@PathVariable int id , @RequestPart Product product, @RequestPart MultipartFile imageFile){
    
    
    Product product1 = null;
    try {
      product1 = service.updateProduct(id,product,imageFile);
      
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
    if(product1 != null){
      return  ResponseEntity.ok("Updated successfylly!");
    }
    else
      return new ResponseEntity<>("Failed to update!", HttpStatus.BAD_REQUEST);
  }
  
  @DeleteMapping("/product/{id}")
  public ResponseEntity<String>  deleteProduct(@PathVariable int id){
    Product product = service.getProductById(id);
    if(product != null){
      service.deleteProduct(id);
      return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    else
      return new ResponseEntity<>("Product Not found!!",HttpStatus.NOT_FOUND);
  }
  
  @GetMapping("/products/search")
  public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
    List<Product> products = service.searchProducts(keyword);
    return ResponseEntity.ok(products);
  }
}
