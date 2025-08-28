package com.aakash.ecommerce.ecommerce_api.controller;

import com.aakash.ecommerce.ecommerce_api.model.Product;
import com.aakash.ecommerce.ecommerce_api.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("getProducts")
    public List<Product> getProducts(){
        return service.getProduct();
    }

    @GetMapping("getProduct/{id}")
    public Optional<Product> getProduct(@PathVariable Integer id){
        return service.getProductById(id);
    }

    @PostMapping("addProduct")
    public Product addProduct(@RequestBody Product request){
        return service.addProduct(request);
    }

    @DeleteMapping("deleteProduct/{productid}")
    public void deleteProduct(@PathVariable Integer productid){
        service.delete(productid);
    }

    @PutMapping("updateProduct")
    public Product updateProduct(@RequestBody Product product){
        return service.update(product);
    }
}
