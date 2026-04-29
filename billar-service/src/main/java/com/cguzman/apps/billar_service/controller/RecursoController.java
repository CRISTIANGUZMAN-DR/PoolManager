package com.cguzman.apps.billar_service.controller;


import com.cguzman.apps.billar_service.dto.ProductDto;
import com.cguzman.apps.billar_service.dto.RecursoDto;
import com.cguzman.apps.billar_service.model.Recurso;
import com.cguzman.apps.billar_service.service.ProductService;
import com.cguzman.apps.billar_service.service.RecursoService;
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
@RequestMapping("/app-billar/recursos")
@Tag(name = "Recursos", description = "Controlador de recursos")
public class RecursoController {

    private final RecursoService service;

    @GetMapping
    @Operation(summary = "Listar recursos", description = "Lista todos los recursos registrados")
    public ResponseEntity<List<RecursoDto>> list(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Listar recurso", description = "Lista el recurso con el id referenciado")
    public ResponseEntity<RecursoDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear recurso", description = "Crea un recurso")
    public ResponseEntity<RecursoDto> create(@RequestBody @Valid RecursoDto recursoDto){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.create(recursoDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar recurso", description = "Elimina un recurso con el id referenciado")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public ResponseEntity<?> filter(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String tipo)
    {
        return ResponseEntity.ok(service.filter(name, tipo));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<RecursoDto> changePrice(@PathVariable Long id, @RequestParam Double price){
        return ResponseEntity.ok(service.changePrice(id, price));
    }
}
