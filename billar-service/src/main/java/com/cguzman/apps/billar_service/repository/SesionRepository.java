package com.cguzman.apps.billar_service.repository;

import com.cguzman.apps.billar_service.model.Sesion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface SesionRepository extends CrudRepository<Sesion, Long> {
    Optional<Sesion> findByRecursoNombre(String name);

    @Query("Select s " +
            "FROM Sesion s " +
            "WHERE s.estado = 'INICIADA'")
    List<Sesion> findByEstadoIniciada();

}
