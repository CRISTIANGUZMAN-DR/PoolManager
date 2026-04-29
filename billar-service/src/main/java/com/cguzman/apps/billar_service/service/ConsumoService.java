package com.cguzman.apps.billar_service.service;

import com.cguzman.apps.billar_service.dto.ConsumoRequest;
import com.cguzman.apps.billar_service.dto.ConsumoResponse;
import com.cguzman.apps.billar_service.enums.EstadoSesion;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundException;
import com.cguzman.apps.billar_service.exception.SesionTerminatedException;
import com.cguzman.apps.billar_service.mapper.ConsumoMapper;
import com.cguzman.apps.billar_service.model.Consumo;
import com.cguzman.apps.billar_service.model.Product;
import com.cguzman.apps.billar_service.model.Sesion;
import com.cguzman.apps.billar_service.repository.ConsumoRepository;
import com.cguzman.apps.billar_service.repository.ProductRepository;
import com.cguzman.apps.billar_service.repository.SesionRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsumoService {

    private final ConsumoRepository consumoRepository;
    private final SesionRepository sesionRepository;
    private final ProductRepository productRepository;
    private final SesionService sesionService;
    private final ConsumoMapper consumoMapper;

    public @Nullable List<ConsumoResponse> findAll() {
        List<ConsumoResponse> list = new ArrayList<>();
        List<Consumo> consumoList = (List<Consumo>) consumoRepository.findAll();
        consumoList.forEach(consumo -> {
            list.add(consumoMapper.toResponse(consumo));
        });
        return list;
    }

    public @Nullable ConsumoResponse findById(Long id) {
        Consumo consumo = consumoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("consumo", id));
        return consumoMapper.toResponse(consumo);

    }

    public @Nullable ConsumoResponse create(ConsumoRequest consumoRequest) {
        Product product = productRepository.findById(consumoRequest.getProductId())
                .orElseThrow(() -> new RecursoNotFoundException("producto", consumoRequest.getProductId()));
        Sesion sesion = sesionRepository.findById(consumoRequest.getSesionId())
                .orElseThrow(() -> new RecursoNotFoundException("sesion", consumoRequest.getSesionId()));
        if(sesion.getEstado() == EstadoSesion.TERMINADA){
            throw new SesionTerminatedException(sesion.getId());
        }
        Consumo consumo = consumoMapper.toEntity(consumoRequest);
        sesion.addConsumo(consumo);
        product.addConsumo(consumo);
        consumo.setTotal(consumo.getCantidad() * consumo.getProduct().getPrecio());
        Consumo consumoDb = consumoRepository.save(consumo);
        sesionService.actualizarTotal(sesion.getId());
        return consumoMapper.toResponse(consumoDb);
    }

    public void delete(Long id) {
        Consumo consumo = consumoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("consumo", id));
        consumoRepository.delete(consumo);
    }

    public @Nullable ConsumoResponse actualizarTotal(Long id) {
        Consumo consumo = consumoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("consumo", id));
        consumo.setTotal(consumo.getCantidad() * consumo.getProduct().getPrecio());
        return consumoMapper.toResponse(consumoRepository.save(consumo));
    }
}
