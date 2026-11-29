package com.abdulhafiz.E_Commerce_Backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
public class ProductBrand {
    @Column(name = "Brand_Name")
    private String brandName;
    @Column(name = "Brand_Description")
    private String brandDescription;

    public ProductBrand(String brandName){
        this.brandName = brandName;
    }

}
