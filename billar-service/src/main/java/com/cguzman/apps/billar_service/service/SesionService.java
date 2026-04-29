package com.cguzman.apps.billar_service.service;

import com.cguzman.apps.billar_service.dto.SesionRequest;
import com.cguzman.apps.billar_service.dto.SesionRespone;
import com.cguzman.apps.billar_service.enums.EstadoRecurso;
import com.cguzman.apps.billar_service.enums.EstadoSesion;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundException;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundStringException;
import com.cguzman.apps.billar_service.exception.RecursoOcupadoException;
import com.cguzman.apps.billar_service.exception.SesionTerminatedException;
import com.cguzman.apps.billar_service.mapper.SesionMapper;
import com.cguzman.apps.billar_service.model.Consumo;
import com.cguzman.apps.billar_service.model.Recurso;
import com.cguzman.apps.billar_service.model.Sesion;
import com.cguzman.apps.billar_service.repository.RecursoRepository;
import com.cguzman.apps.billar_service.repository.SesionRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SesionService {

    private final SesionRepository sesionRepository;
    private final RecursoRepository recursoRepository;
    private final SesionMapper sesionMapper;

    public @Nullable List<SesionRespone> findAll() {
        List<SesionRespone> list = new ArrayList<>();
        List<Sesion> sesionList = (List<Sesion>) sesionRepository.findAll();
        sesionList.forEach(sesion -> {
            list.add(sesionMapper.toResponse(sesion));
        });
        return list;
    }

    public @Nullable SesionRespone findById(Long id) {
        Sesion sesion = sesionRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("sesion", id));
        return sesionMapper.toResponse(sesion);

    }

    public @Nullable SesionRespone create(SesionRequest sesionRequest) {
        Recurso recurso = recursoRepository.findById(sesionRequest.getRecursoId()).orElseThrow(() -> new RecursoNotFoundException("recurso", sesionRequest.getRecursoId()));
        if(recurso.getEstado() == EstadoRecurso.OCUPADO){
            throw new RecursoOcupadoException(recurso.getNombre());
        }
        Sesion sesion = sesionMapper.toEntity(recurso);
        double total = 0.0;
        if(sesion.getConsumos() != null){
        for(Consumo consumo : sesion.getConsumos()){
            total += consumo.getTotal();
        }
        }
        sesion.setTotal(total);
        recurso.setEstado(EstadoRecurso.OCUPADO);
        recursoRepository.save(recurso);
        sesionRepository.save(sesion);
        return sesionMapper.toResponse(sesion);
    }

    public @Nullable SesionRespone actualizarTotal(Long id) {
        Sesion sesion = sesionRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("sesion", id));
        double total = 0.0;
        if(sesion.getConsumos() != null){
            for(Consumo consumo : sesion.getConsumos()){
                total += consumo.getTotal();
            }
        }
        sesion.setTotal(total);
        return sesionMapper.toResponse(sesionRepository.save(sesion));
    }

    public void delete(Long id) {
        Sesion sesion = sesionRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("sesion", id));
        sesionRepository.delete(sesion);
    }

    public @Nullable SesionRespone findByRecursoName(String name) {
        Sesion sesion = sesionRepository.findByRecursoNombre(name).orElseThrow(() -> new RecursoNotFoundStringException("sesion", name));
        return sesionMapper.toResponse(sesion);
    }

    public @Nullable SesionRespone finalizar(Long id) {
        Sesion sesion = sesionRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("sesion", id));
        Recurso recurso = sesion.getRecurso();
        if(sesion.getEstado() == EstadoSesion.TERMINADA){
            throw new SesionTerminatedException(sesion.getId());
        }
        sesion.setEstado(EstadoSesion.TERMINADA);
        sesion.setHoraFin(LocalDateTime.now());
        Double totalTiempo = calcularValorTiempoJugado(sesion);
        sesion.setTotal(sesion.getTotal() + totalTiempo);
        recurso.setEstado(EstadoRecurso.LIBRE);
        recursoRepository.save(recurso);
        return sesionMapper.toResponse(sesionRepository.save(sesion));
    }

    private Double calcularValorTiempoJugado(Sesion sesion) {
        LocalDateTime inicio = sesion.getHoraInicio();
        LocalDateTime fin = sesion.getHoraFin();
        Double valorHora = sesion.getRecurso().getPrecioPorHora();
        Duration duration = Duration.between(inicio,fin);
        double horas = (double) duration.toMinutes() / 60;
        return horas * valorHora;
    }

    public @Nullable List<SesionRespone> findSessionsActivas() {
        List<Sesion> listSesion = sesionRepository.findByEstadoIniciada();
        List<SesionRespone> list = new ArrayList<>();
        listSesion.forEach(lista ->{
            list.add(sesionMapper.toResponse(lista));
        });
        return list;
    }
}
