package com.cguzman.apps.billar_service.mapper;

import com.cguzman.apps.billar_service.dto.ConsumoRequest;
import com.cguzman.apps.billar_service.dto.ConsumoResponse;
import com.cguzman.apps.billar_service.model.Consumo;
import org.springframework.stereotype.Component;

@Component
public class ConsumoMapper {
    public Consumo toEntity(ConsumoRequest consumoRequest){
        return Consumo.builder()
                .cantidad(consumoRequest.getCantidad() != null ?
                        consumoRequest.getCantidad()
                        : 1)
                .build();
    }

    public ConsumoResponse toResponse(Consumo consumo){
        return ConsumoResponse.builder()
                .id(consumo.getId())
                .cantidad(consumo.getCantidad())
                .product(consumo.getProduct())
                .sesionId(consumo.getSesion().getId())
                .total(consumo.getTotal())
                .build();
    }
}
