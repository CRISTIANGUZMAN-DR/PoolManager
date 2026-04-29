package com.cguzman.apps.billar_service.controller;

import com.cguzman.apps.billar_service.dto.ConsumoResponse;
import com.cguzman.apps.billar_service.dto.SesionRequest;
import com.cguzman.apps.billar_service.dto.SesionRespone;
import com.cguzman.apps.billar_service.service.SesionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app-billar/sessions")
@RequiredArgsConstructor
@Tag(name = "Sesion", description = "Sesion de consumos")
public class SesionController {

    private final SesionService service;

    @GetMapping
    @Operation(summary = "Listar sesiones", description = "Lista todas las sesiones registradas")
    public ResponseEntity<List<SesionRespone>> list(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Listar sesion", description = "Lista la sesion con el id referenciado")
    public ResponseEntity<SesionRespone> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/activas")
    @Operation(summary = "Listar sesiones activas", description = "Lista las sesiones con estado iniciado")
    public ResponseEntity<List<SesionRespone>> findSessionsActivas(){
        return ResponseEntity.ok(service.findSessionsActivas());
    }

    @PostMapping
    @Operation(summary = "Crear sesion", description = "Crea una sesion")
    public ResponseEntity<SesionRespone> create(@RequestBody @Valid SesionRequest sesionRequest){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.create(sesionRequest));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar sesion", description = "Elimina una sesion con el id referenciado")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recurso/{name}")
    @Operation(summary = "Buscar sesion", description = "Busca por el nombre del recurso")
    public ResponseEntity<SesionRespone> findByRecursoName(@PathVariable String name){
        return ResponseEntity.ok(service.findByRecursoName(name));
    }

    @PatchMapping("/{id}/finalizar")
    @Operation(summary = "Finalizar sesion", description = "Cambia el estado de la sesion a TERMINADA")
    public ResponseEntity<SesionRespone> finalizar(@PathVariable Long id){
        return ResponseEntity.ok(service.finalizar(id));
    }

    @PatchMapping("/{id}/total")
    @Operation(summary = "Actualizar total", description = "Actualiza el valor total de la sesion con todas sus variables")
    public ResponseEntity<SesionRespone> actualizarTotal(@PathVariable Long id){
        return ResponseEntity.ok(service.actualizarTotal(id));
    }
}
