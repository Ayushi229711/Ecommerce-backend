package com.ayushi.ecommerceBackend.Repository;

import com.ayushi.ecommerceBackend.Entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product,String> {
}
