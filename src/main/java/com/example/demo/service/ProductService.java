package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;

    public  List<Product> getAllProducts() {

       return productRepository.findAll();
       
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

     public Product getProductById(int id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Product not found with id " + id));
    }

    public Product updateProductById(int id, Product updatedProduct) {
         
        Product existingProduct = getProductById(id);
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setBrand(updatedProduct.getBrand());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());        
        existingProduct.setStockQuantity(updatedProduct.getStockQuantity());
        existingProduct.setProductAvailable(updatedProduct.isProductAvailable());
        existingProduct.setReleaseDate(updatedProduct.getReleaseDate());
         productRepository.save(existingProduct);
         return existingProduct;
    }

    public void deleteProductById(int id) {
        Product product = getProductById(id); // ensures 404 if not exists
        productRepository.delete(product);
    }

    public List<Product> searchProducts(String keyword) {
        
        return productRepository.searchProductsByKeyword(keyword);
       
    }

    
}
