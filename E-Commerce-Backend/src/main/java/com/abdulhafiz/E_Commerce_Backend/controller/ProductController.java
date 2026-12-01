package com.abdulhafiz.E_Commerce_Backend.controller;

import com.abdulhafiz.E_Commerce_Backend.model.Product;
import com.abdulhafiz.E_Commerce_Backend.model.ProductImage;
import com.abdulhafiz.E_Commerce_Backend.service.ProductService;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

//import java.util.Collections;
import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/hafmart")
@Data
public class ProductController {

    private ProductService service;

    public ProductController(ProductService service){
        this.service=service;
    }

    @RequestMapping("/")
    public ResponseEntity<String> welcome(){
        String greatings = "Welcome to Hafmart E-commerce Website, We are Dedicated to Serve You Better..." +
                "\nThis Site is under Construction...";
        return new ResponseEntity<>(greatings, HttpStatus.OK);

    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products = service.getAllProducts();
        return new  ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){

        Product product = service.getProductById(id);

        if(product.getProductId() == id){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }else
            return new ResponseEntity<>(product, HttpStatus.NOT_FOUND);
    }

    @PostMapping("/addProduct")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product,
                                        @RequestPart("productImage") MultipartFile productImage){
        try {
            Product addedProduct = service.addProduct(product, productImage);
            return new ResponseEntity<>(addedProduct, HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> addProductImageById(@PathVariable int productId) {
        Product product = service.getProductById(productId);
        byte[] imageData = null;
        if (product.getProductId() == productId) {
            imageData = product.getProductImage().getImageData();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getProductImage().getImageType()))
                .body(imageData);
    }
}
