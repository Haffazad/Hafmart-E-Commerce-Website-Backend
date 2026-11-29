package com.abdulhafiz.E_Commerce_Backend.service;

import com.abdulhafiz.E_Commerce_Backend.model.Product;
import com.abdulhafiz.E_Commerce_Backend.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@Data
public class ProductService {

    private ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository=repository;
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Product getProductById(int id) {
        return repository.findById(id).orElse(new Product());
    }

    public Product addProduct(Product product, MultipartFile productImage) {

        product.getProductImage().setImageName(productImage.getOriginalFilename());
        product.getProductImage().setImageType(productImage.getContentType());
        try {
            product.getProductImage().setImageData(productImage.getBytes());
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }
        return repository.save(product);
    }
}
