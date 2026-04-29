package com.cguzman.apps.billar_service.service;

import com.cguzman.apps.billar_service.dto.ProductDto;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundException;
import com.cguzman.apps.billar_service.mapper.ProductMapper;
import com.cguzman.apps.billar_service.model.Product;
import com.cguzman.apps.billar_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public @Nullable List<ProductDto> findAll() {
        List<ProductDto> list = new ArrayList<>();
        List<Product> productList = (List<Product>) productRepository.findAll();
        productList.forEach(product -> {
            list.add(productMapper.toResponse(product));
        });
        return list;
    }

    public @Nullable ProductDto findById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("product", id));
        return productMapper.toResponse(product);
    }

    public @Nullable ProductDto create(ProductDto productoDto) {
        Product product = productRepository.save(productMapper.toEntity(productoDto));
        return productMapper.toResponse(product);
    }

    public void delete(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("product", id));
        productRepository.delete(product);
    }
}
