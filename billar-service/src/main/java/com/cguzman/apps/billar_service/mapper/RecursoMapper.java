package com.cguzman.apps.billar_service.mapper;

import com.cguzman.apps.billar_service.dto.RecursoDto;
import com.cguzman.apps.billar_service.enums.EstadoRecurso;
import com.cguzman.apps.billar_service.model.Recurso;
import org.springframework.stereotype.Component;

@Component
public class RecursoMapper {
    public Recurso toEntity(RecursoDto recursoDto){
        return Recurso.builder()
                .nombre(recursoDto.getNombre())
                .tipo(recursoDto.getTipo())
                .estado(recursoDto.getEstado() != null
                        ? recursoDto.getEstado()
                        : EstadoRecurso.LIBRE)
                .precioPorHora(recursoDto.getPrecioPorHora())
                .build();
    }

    public RecursoDto toResponse(Recurso recurso){
        return RecursoDto.builder()
                .id(recurso.getId())
                .nombre(recurso.getNombre())
                .tipo(recurso.getTipo())
                .estado(recurso.getEstado())
                .precioPorHora(recurso.getPrecioPorHora())
                .build();
    }
}
