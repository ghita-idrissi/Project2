
package com.idrissi.project2.product.service;

import org.springframework.stereotype.Service;

import com.idrissi.project2.product.api.request.ProductRequest;
import com.idrissi.project2.product.api.request.UpdateProductRequest;
import com.idrissi.project2.product.api.response.ProductResponse;
import com.idrissi.project2.product.domain.Product;
import com.idrissi.project2.product.repository.ProductRepository;
import com.idrissi.project2.product.support.ProductMapper;
import com.idrissi.project2.product.support.ProductExceptionSupplier;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository,
                          ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest productRequest) {
        Product product = productRepository.save(
                productMapper.toProduct(productRequest));

        return productMapper.toProductResponse(product);
    }

    public ProductResponse find(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        return productMapper.toProductResponse(product);
    }

    public ProductResponse update(Long id,
                                  UpdateProductRequest updateProductRequest) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        productRepository.save(
                productMapper.toProduct(product, updateProductRequest));

        return productMapper.toProductResponse(product);
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    public void delete(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        productRepository.deleteById(product.getId());
    }
}
