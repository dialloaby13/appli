package com.appli.services;

import com.appli.dto.request.ProductRequest;
import com.appli.dto.response.ProductResponse;
import com.appli.entity.Product;
import com.appli.exception.BusinessException;
import com.appli.exception.ResourceNotFoundException;
import com.appli.mapper.ProductMapper;
import com.appli.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponse createProduct(ProductRequest request) {

        if (productRepository.existsByReference(request.reference())) {
            throw new BusinessException("Cette référence produit existe déjà.");
        }

        Product product = productMapper.toEntity(request);

        return productMapper.toResponse(productRepository.save(product));
    }


    @Transactional(readOnly = true)
    public List<ProductResponse> getProducts() {

        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {

        return productMapper.toResponse(findProduct(id));
    }


    public ProductResponse updateProduct(
            Long id,
            ProductRequest request
    ) {

        Product product = findProduct(id);

        productRepository.findByReference(request.reference())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessException("Cette référence est déjà utilisée.");
                });

        productMapper.updateEntity(product, request);

        return productMapper.toResponse(
                productRepository.save(product)
        );
    }


    public void deleteProduct(Long id) {

        Product product = findProduct(id);

        if (!product.getOrderDetails().isEmpty()) {
            throw new BusinessException("Impossible de supprimer un produit déjà commandé.");
        }

        productRepository.delete(product);
    }


    @Transactional(readOnly = true)
    public List<ProductResponse> searchProducts(String name) {

        return productRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public List<ProductResponse> getAvailableProducts() {

        return productRepository.findByStockGreaterThan(0)
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }


    private Product findProduct(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable : " + id));
    }
}
