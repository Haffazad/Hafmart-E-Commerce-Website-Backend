package com.abdulhafiz.E_Commerce_Backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
public class ProductCategory {
    @Column(name = "Product_Category_Name")
    private String productCategoryName;
    @Column(name = "Product_Category_Description")
    private String productCategoryDescription;

    public ProductCategory(String productCategoryName){
        this.productCategoryName = productCategoryName;
    }
}
