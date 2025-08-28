package com.aakash.ecommerce.ecommerce_api.service;

import com.aakash.ecommerce.ecommerce_api.model.Product;
import com.aakash.ecommerce.ecommerce_api.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    IProductRepository repo;

    public List<Product> getProduct(){
        return repo.findAll();
    }

    public Optional<Product> getProductById(Integer id){
        return repo.findById(id);
    }

    public Product addProduct(Product product) {
        return repo.save(product);  // returns saved entity with generated ID
    }

    public void delete(Integer productId){
        repo.deleteById(productId);
    }

    public Product update(Product product) {
        Product productDB = repo.findById(product.getProductId()).orElseThrow();
        // Update fields accordingly;
        productDB.setProductName(product.getProductName());
        productDB.setPrice(product.getPrice());
        productDB.setProductDescription(product.getProductDescription());
        productDB.setCategory(product.getCategory());
        productDB.setQuantity(product.getQuantity());
        return repo.save(productDB);
    }
}
