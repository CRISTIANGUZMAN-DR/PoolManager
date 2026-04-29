package com.cguzman.apps.billar_service.controller;

import com.cguzman.apps.billar_service.dto.ConsumoResponse;
import com.cguzman.apps.billar_service.dto.ConsumoRequest;
import com.cguzman.apps.billar_service.service.ConsumoService;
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
@RequestMapping("/app-billar/consumos")
@Tag(name = "Consumo", description = "Controlador de consumos")
public class ConsumoController {

    private final ConsumoService service;

    @GetMapping
    @Operation(summary = "Listar consumos", description = "Lista todos los consumos registrados")
    public ResponseEntity<List<ConsumoResponse>> list(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Listar consumo", description = "Lista el consumo con el id referenciado")
    public ResponseEntity<ConsumoResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear consumo", description = "Crea un consumo")
    public ResponseEntity<ConsumoResponse> create(@RequestBody @Valid ConsumoRequest consumoRequest){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.create(consumoRequest));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar consumo", description = "Elimina un consumo con el id referenciado")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/total")
    @Operation(summary = "Actualiza el total del consumo", description = "Actualiza el valor total del consumo")
    public ResponseEntity<ConsumoResponse> actualizarTotal(@PathVariable Long id){
        return ResponseEntity.ok(service.actualizarTotal(id));
    }

}
