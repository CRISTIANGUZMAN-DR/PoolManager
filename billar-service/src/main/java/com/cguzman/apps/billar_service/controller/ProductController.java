package com.cguzman.apps.billar_service.controller;


import com.cguzman.apps.billar_service.dto.ProductDto;
import com.cguzman.apps.billar_service.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/app-billar/products")
@Tag(name = "Producto", description = "Controlador de productos")
public class ProductController {

    private final ProductService service;

    @GetMapping
    @Operation(summary = "Listar usuarios", description = "Lista todos los usuarios registrados")
    public ResponseEntity<List<ProductDto>> list(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Listar usuario", description = "Lista el usuario con el id referenciado")
    public ResponseEntity<ProductDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear usuario", description = "Crea un usuario")
    public ResponseEntity<ProductDto> create(@RequestBody @Valid ProductDto productoDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.create(productoDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario", description = "Elimina usuario con el id referenciado")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
