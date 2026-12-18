package com.abdulhafiz.E_Commerce_Backend.service;

import com.abdulhafiz.E_Commerce_Backend.model.Product;
import com.abdulhafiz.E_Commerce_Backend.model.ProductImage;
import com.abdulhafiz.E_Commerce_Backend.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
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

        if(productImage != null && !productImage.isEmpty()) {
            ProductImage image = new ProductImage();
            image.setImageName(productImage.getOriginalFilename());
            image.setImageType(productImage.getContentType());
            try {
                image.setImageData(productImage.getBytes());
            } catch (IOException e) {
                System.out.println(e.getMessage());
                throw new RuntimeException(e);
            }
            product.setProductImage(image);
        }
        return repository.save(product);
    }

    public Product updateProductById(Integer id, Product product, MultipartFile productImage) {

        Product fetchedProduct = getProductById(id);

        if(fetchedProduct != null && fetchedProduct.getProductId() != null) {

            fetchedProduct.setProductId(product.getProductId());
            fetchedProduct.setProductName(product.getProductName());
            fetchedProduct.setProductPrice(product.getProductPrice());
            fetchedProduct.getProductBrand().setBrandName(product.getProductBrand().getBrandName());
            fetchedProduct.getProductBrand().setBrandDescription(product.getProductBrand().getBrandDescription());
            fetchedProduct.getProductCategory().setProductCategoryName(product.getProductCategory().getProductCategoryName());
            fetchedProduct.getProductCategory().setProductCategoryDescription(product.getProductCategory().getProductCategoryDescription());
            fetchedProduct.setAvailable(product.isAvailable());
            fetchedProduct.setProductDescription(product.getProductDescription());
            fetchedProduct.setReleaseDate(product.getReleaseDate());
            fetchedProduct.setUpdatedAt(product.getUpdatedAt());

            if(productImage != null && !productImage.isEmpty()) {
                ProductImage image = new ProductImage();
                image.setImageName(productImage.getOriginalFilename());
                image.setImageType(productImage.getContentType());
                try {
                    image.setImageData(productImage.getBytes());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                product.setProductImage(image);
            }else {
                product.toString();
            }
        }

        assert fetchedProduct != null;
        return repository.save(fetchedProduct);
    }

    public void  deleteProductById(Integer id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Product> searchProductsByKeyword(String keyword) {
        return repository.searchProductByKeyword(keyword);
    }

    public Page<Product> productsByPages(Pageable pageable) {
        return repository.findAll(pageable);
    }
}
