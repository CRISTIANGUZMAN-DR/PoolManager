package com.cguzman.apps.billar_service.model;


import com.cguzman.apps.billar_service.enums.EstadoRecurso;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "recursos")
@NoArgsConstructor
@Getter @Setter
@AllArgsConstructor
@Builder
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nombre;
    private String tipo;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private EstadoRecurso estado = EstadoRecurso.LIBRE;

    private Double precioPorHora;

    @OneToMany(mappedBy = "recurso")
    @JsonIgnore
    private List<Sesion> sesiones = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Recurso recurso = (Recurso) o;
        return Objects.equals(id, recurso.id) && Objects.equals(nombre, recurso.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }
}