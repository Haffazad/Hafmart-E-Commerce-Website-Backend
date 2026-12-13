package com.abdulhafiz.E_Commerce_Backend.model;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
/*import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;*/
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
//import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Data
@NoArgsConstructor(onConstructor_ = @JsonCreator)
@AllArgsConstructor
//@Component
@Table(name = "Products_Table")
public class Product {

    @Id
    @Column(name = "Product_Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(name = "Product_Name")
    private String productName;

    @Column(name = "Product_Description")
    private String productDescription;

    @Column(name = "Product_Price", precision = 19, scale = 2)
    private BigDecimal productPrice;

    //@CreatedDate
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "Release_Date", updatable = true,  insertable = true/*, columnDefinition = "DATE DEFAULT CURRENT_DATE"*/)
    private LocalDate releaseDate;

    //@LastModifiedDate
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "Updated_At"/*nullable = false*//*, columnDefinition = "DATE DEFAULT CURRENT_DATE"*/)
    private LocalDate updatedAt;

    @Column(name = "Availability")
    private boolean available;

    @Column(name = "Product_Quantity", check = @CheckConstraint(constraint = "Product_Quantity BETWEEN 1 AND 250"))
    private Integer productQuantity;

    @Embedded
    private ProductCategory productCategory;

    @Embedded
    private ProductBrand productBrand;

    @Embedded
    private ProductImage productImage;

    public Product(ProductCategory productCategory){
        this.productCategory = productCategory;
    }

    public Product(ProductBrand productBrand){
        this.productBrand = productBrand;
    }

    public Product(ProductImage productImage){
        this.productImage = productImage;
    }

}
