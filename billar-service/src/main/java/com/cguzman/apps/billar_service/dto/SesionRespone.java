package com.cguzman.apps.billar_service.dto;

import com.cguzman.apps.billar_service.enums.EstadoSesion;
import com.cguzman.apps.billar_service.model.Consumo;
import com.cguzman.apps.billar_service.model.Recurso;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SesionRespone {

    private Long id;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private EstadoSesion estado;
    private Recurso recurso;
    private Double total;
    private List<Consumo> consumos = new ArrayList<>();
}
