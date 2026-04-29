package com.cguzman.apps.billar_service.mapper;

import com.cguzman.apps.billar_service.dto.ProductDto;
import com.cguzman.apps.billar_service.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toEntity(ProductDto productoDto){
        return Product.builder()
                .nombre(productoDto.getNombre())
                .precio(productoDto.getPrecio())
                .build();
    }

    public ProductDto toResponse(Product product){
        return ProductDto.builder()
                .id(product.getId())
                .nombre(product.getNombre())
                .precio(product.getPrecio())
                .build();
    }
}
