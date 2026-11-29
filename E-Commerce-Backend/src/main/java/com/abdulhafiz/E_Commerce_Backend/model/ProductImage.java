package com.abdulhafiz.E_Commerce_Backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class ProductImage {

    @Column(name = "image_name")
    private String imageName;

    @Column(name = "image_type")
    private String imageType;

    @Column(name = "image_data")
    @Lob
    private byte[] imageData;
}
