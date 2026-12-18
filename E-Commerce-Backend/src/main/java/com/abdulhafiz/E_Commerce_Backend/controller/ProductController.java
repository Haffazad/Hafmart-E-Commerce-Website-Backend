package com.abdulhafiz.E_Commerce_Backend.controller;

import com.abdulhafiz.E_Commerce_Backend.model.Product;
import com.abdulhafiz.E_Commerce_Backend.model.ProductImage;
import com.abdulhafiz.E_Commerce_Backend.service.ProductService;
import lombok.Data;
import org.apache.catalina.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

//import java.util.Collections;
import java.nio.charset.StandardCharsets;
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
        String greetings = "Welcome to Hafmart E-commerce Website, We are Dedicated to Serve You Better..." +
                "\nThis Site is under Construction...";
        return new ResponseEntity<>(greetings, HttpStatus.OK);

    }
    @GetMapping("/status")
    public ResponseEntity<String> response(){
        return new ResponseEntity<>("No Product Available", HttpStatus.NOT_FOUND);
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products = service.getAllProducts();
        return new  ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id){

        Product product = service.getProductById(id);

        if(product != null && product.getProductId() != null/*product.getProductId().equals(id)*/){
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
    public ResponseEntity<byte[]> getProductImageById(@PathVariable Integer productId) {

        Product product = service.getProductById(productId);

        if(product == null || product.getProductImage() == null ){
            return new ResponseEntity<>("Image Not Found".getBytes(StandardCharsets.UTF_8), HttpStatus.NOT_FOUND);
        }
        ProductImage image = product.getProductImage();
        byte[] imageData = image.getImageData();

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getProductImage().getImageType()))
                .body(imageData);

        /*byte[] imageData;
        if (product.getProductId() == productId) {
            imageData = product.getProductImage().getImageData();
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getProductImage().getImageType()))
                .body(imageData);*/
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProductById(@PathVariable Integer id,
                                                   @RequestPart("product") Product product,
                                                   @RequestPart(value = "productImage", required = false) MultipartFile productImage){
        Product initalProduct = service.getProductById(id);
        if(initalProduct != null && initalProduct.getProductId() != null /*initalProduct.getProductId().equals(id)*/){
            Product updatedProduct = service.updateProductById(id, product, productImage);
            if(updatedProduct != null){
                return new  ResponseEntity<>("Product Updated Successfully", HttpStatus.OK);
            }else
                return new ResponseEntity<>("Error Updating Product", HttpStatus.BAD_REQUEST);
        }else
            return new ResponseEntity<>("No Product Available", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable Integer id){

        Product product = service.getProductById(id);

        if(product != null && product.getProductId() != null){
            service.deleteProductById(id);
            return new ResponseEntity<>("Product Deleted Successfully", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("No Product Available", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProductsByKeyword(@RequestParam String keyword){
        System.out.println("searching with " + keyword);
        List<Product> products = service.searchProductsByKeyword(keyword);
        return new ResponseEntity<>(products, HttpStatus.FOUND);
    }

    @GetMapping("products/page")
    public ResponseEntity<Page<Product>> productsByPages(@PageableDefault(page = 0, size = 2) Pageable  pageable ){

        Page<Product> productPage = service.productsByPages(pageable);

        return new ResponseEntity<>(productPage, HttpStatus.OK);
    }
}
