package com.cguzman.apps.billar_service.repository;

import com.cguzman.apps.billar_service.model.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}
