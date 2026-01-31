package com.ecommerce.productcatalog.service;

import com.ecommerce.productcatalog.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    public List<Product> getAllProducts(){
        Product product = new Product();
        product.setProductId(UUID.randomUUID().toString());
        product.setProductName("Test");
        product.setPrice(1000.00);
        return List.of(product);
    }
}
