package com.abdulhafiz.E_Commerce_Backend.repository;

import com.abdulhafiz.E_Commerce_Backend.model.Product;
import jakarta.persistence.QueryHint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {

    //JPQL

    @Override
    @Query("SELECT p FROM Product p")
    @QueryHints(@QueryHint(name = "org.hibernate.cacheable", value = "true"))
    List<Product> findAll();

    @Query("SELECT p FROM Product p WHERE " +
            "LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "+
            "LOWER(p.productDescription) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "+
            "LOWER(p.productBrand.brandName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.productCategory.productCategoryName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProductByKeyword(@Param("keyword")  String keyword);

    //Page<Product> productsByPages(String category, Pageable pageable);
}
