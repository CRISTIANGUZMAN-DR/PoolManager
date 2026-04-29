package com.cguzman.apps.billar_service.mapper;

import com.cguzman.apps.billar_service.dto.SesionRespone;
import com.cguzman.apps.billar_service.enums.EstadoSesion;
import com.cguzman.apps.billar_service.model.Recurso;
import com.cguzman.apps.billar_service.model.Sesion;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SesionMapper {
    public Sesion toEntity(Recurso recurso){
        return Sesion.builder()
                .horaInicio(LocalDateTime.now())
                .estado(EstadoSesion.INICIADA)
                .recurso(recurso)
                .build();
    }

    public SesionRespone toResponse(Sesion sesion){
        return SesionRespone.builder()
                .id(sesion.getId())
                .estado(sesion.getEstado())
                .horaInicio(sesion.getHoraInicio())
                .horaFin(sesion.getHoraFin())
                .recurso(sesion.getRecurso())
                .consumos(sesion.getConsumos())
                .total(sesion.getTotal())
                .build();
    }
}
