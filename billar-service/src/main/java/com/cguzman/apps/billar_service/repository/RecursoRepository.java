package com.cguzman.apps.billar_service.repository;

import com.cguzman.apps.billar_service.model.Recurso;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface RecursoRepository extends CrudRepository<Recurso, Long> {

    @Query("Select r " +
            "FROM Recurso r " +
            "WHERE UPPER(:name) = UPPER(r.nombre)")
    Optional<Recurso> findByName(String name);

    @Query("SELECT r " +
            "FROM Recurso r " +
            "WHERE UPPER(:tipo) = UPPER(r.tipo)")
    List<Recurso> findByTipo(String tipo);

    boolean existsByNombre(String nombre);
}
