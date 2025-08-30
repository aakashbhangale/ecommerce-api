package com.aakash.ecommerce.ecommerce_api.controller;

import com.aakash.ecommerce.ecommerce_api.exception.ResourceNotFoundException;
import com.aakash.ecommerce.ecommerce_api.model.Product;
import com.aakash.ecommerce.ecommerce_api.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Validated
@RequestMapping("/admin")
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("getProducts")
    public List<Product> getProducts(){
        return service.getProduct();
    }

    @GetMapping("getProduct/{id}")
    public Optional<Product> getProduct(@PathVariable Integer id){
        return Optional.ofNullable(service.getProductById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id)));
    }

    @PostMapping("addProduct")
    public Product addProduct(@Valid @RequestBody Product request){
        return service.addProduct(request);
    }

    @DeleteMapping("deleteProduct/{productid}")
    public void deleteProduct(@PathVariable Integer productid){
        service.delete(productid);
    }

    @PutMapping("updateProduct")
    public Product updateProduct(@Valid @RequestBody Product product){
        return service.update(product);
    }
}
