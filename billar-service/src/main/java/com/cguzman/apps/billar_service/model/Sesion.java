package com.cguzman.apps.billar_service.model;

import com.cguzman.apps.billar_service.enums.EstadoSesion;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sessions")
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
@Builder
public class Sesion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;

    @Enumerated(EnumType.STRING)
    private EstadoSesion estado;

    @ManyToOne
    @JoinColumn(name = "recurso_id")
    private Recurso recurso;

    private Double total = 0.0;

    @OneToMany(mappedBy = "sesion")
    private List<Consumo> consumos = new ArrayList<>();

    public void addConsumo(Consumo consumo){
        this.getConsumos().add(consumo);
        consumo.setSesion(this);
    }
}

