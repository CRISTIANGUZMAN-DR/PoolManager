package com.cguzman.apps.billar_service.controller;


import com.cguzman.apps.billar_service.dto.UserRequest;
import com.cguzman.apps.billar_service.dto.UserResponse;
import com.cguzman.apps.billar_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app-billar/users")
@RequiredArgsConstructor
@Tag(name = "User controller", description = "Controlador de usuario")
public class UserController {

    private final UserService service;

    @GetMapping
    @Operation(summary = "Listar usuarios", description = "Trae todos los usuarios de la bd")
    public ResponseEntity<List<UserResponse>> list(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Lista un usuario", description = "Lista el usuario con el id que se pasa")
    public ResponseEntity<UserResponse> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear un usuario", description = "Crea el usuario en la bd")
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest userRequest){
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(service.create(userRequest));
    }

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Inicia sesion y retorna un token JWT")
    public ResponseEntity<?> login(@RequestBody UserRequest userRequest){
        return ResponseEntity.ok(service.login(userRequest));
    }
}
