package com.cguzman.apps.billar_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Consumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "sesion_id")
    @JsonIgnore
    private Sesion sesion;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Product product;

    private Double total;
}
