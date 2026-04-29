package com.cguzman.apps.billar_service.service;

import com.cguzman.apps.billar_service.dto.RecursoDto;
import com.cguzman.apps.billar_service.exception.RecursoExistenteException;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundException;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundStringException;
import com.cguzman.apps.billar_service.mapper.RecursoMapper;
import com.cguzman.apps.billar_service.model.Recurso;
import com.cguzman.apps.billar_service.repository.RecursoRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecursoService {

    private final RecursoRepository recursoRepository;
    private final RecursoMapper recursoMapper;

    public @Nullable List<RecursoDto> findAll() {
        List<RecursoDto> list = new ArrayList<>();
        List<Recurso> recursoList = (List<Recurso>) recursoRepository.findAll();
        recursoList.forEach(recurso -> {
            list.add(recursoMapper.toResponse(recurso));
        });
        return list;
    }

    public @Nullable RecursoDto findById(Long id) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("recurso", id));
        return recursoMapper.toResponse(recurso);

    }

    public @Nullable RecursoDto create(RecursoDto recursoDto) {
        if(recursoRepository.existsByNombre(recursoDto.getNombre())){
            throw new RecursoExistenteException(recursoDto.getNombre());
        }
        Recurso recurso = recursoRepository.save(recursoMapper.toEntity(recursoDto));
        return recursoMapper.toResponse(recurso);
    }

    public void delete(Long id) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("recurso", id));
        recursoRepository.delete(recurso);
    }

    public @Nullable Object filter(String name, String tipo) {
        if(name != null){
            return filterName(name);
        }else if(tipo!=null) {
            return filterTipo(tipo);
        }else{
            return findAll();
        }
    }

    public @Nullable RecursoDto filterName(String name) {
        Recurso recurso = recursoRepository.findByName(name)
                .orElseThrow(() -> new RecursoNotFoundStringException("recurso", name));
        return recursoMapper.toResponse(recurso);
    }

    public @Nullable List<RecursoDto> filterTipo(String tipo) {
        List<Recurso> recursoList = recursoRepository.findByTipo(tipo);
        List<RecursoDto> recursoDtos = new ArrayList<>();
        recursoList.forEach(recurso -> {
            recursoDtos.add(recursoMapper.toResponse(recurso));
        });
        return recursoDtos;
    }

    public @Nullable RecursoDto changePrice(Long id, Double price) {
        Recurso recurso = recursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("recurso", id));
        recurso.setPrecioPorHora(price);
        return recursoMapper.toResponse(recursoRepository.save(recurso));
    }


}
