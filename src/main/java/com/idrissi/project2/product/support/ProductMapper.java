
package com.idrissi.project2.product.support;

import org.springframework.stereotype.Component;

import com.idrissi.project2.product.api.request.ProductRequest;
import com.idrissi.project2.product.api.request.UpdateProductRequest;
import com.idrissi.project2.product.api.response.ProductResponse;
import com.idrissi.project2.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest productRequest) {
        return new Product(productRequest.getName());
    }

    public Product toProduct(Product product, UpdateProductRequest updateProductRequest) {
        product.setName(updateProductRequest.getName());
        return product;
    }

    public ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName());
    }
}
