package com.appli.mapper;

import com.appli.dto.request.ProductRequest;
import com.appli.dto.response.ProductResponse;
import com.appli.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {

        Product product = new Product();

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStock(request.stock());
        product.setReference(request.reference());

        return product;
    }

    public ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.getReference()
        );
    }

    public void updateEntity(
            Product product,
            ProductRequest request
    ) {

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStock(request.stock());
        product.setReference(request.reference());
    }
}
