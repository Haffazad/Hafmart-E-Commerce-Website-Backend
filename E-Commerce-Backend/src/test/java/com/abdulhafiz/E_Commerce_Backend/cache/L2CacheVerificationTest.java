package com.abdulhafiz.E_Commerce_Backend.cache;

import com.abdulhafiz.E_Commerce_Backend.repository.ProductRepository;
import lombok.Data;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.jpa.properties.hibernate.cache.use_second_level_cache=false",
        "spring.jpa.properties.hibernate.cache.use_query_cache=false",
        "spring.jpa.properties.hibernate.cache.region.factory_class=jcache",
        "spring.jpa.properties.hibernate.jakarta.cache.provider=org.ehcache.jsr107.EhcacheCachingProvider",
        "spring.jpa.properties.hibernate.jakarta.cache.uri=classpath:ehcache.xml",
        "spring.jpa.properties.hibernate.jakarta.cache.missing_cache_strategy=create",
        "spring.jpa.properties.hibernate.generate_statistics=true"
})
public class L2CacheVerificationTest {

    private final ProductRepository repository;

    @Autowired
    public L2CacheVerificationTest(ProductRepository repository)
    {
        this.repository=repository;
    }

    @Test
    public void verifySecondLevelCache(){
        repository.findAll();
        repository.findAll();
    }
}
