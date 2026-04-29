package com.cguzman.apps.billar_service.dto;

import com.cguzman.apps.billar_service.enums.EstadoRecurso;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecursoDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotNull
    @NotBlank
    private String nombre;

    @NotNull
    @NotBlank
    private String tipo;

    private EstadoRecurso estado = EstadoRecurso.LIBRE;

    private Double precioPorHora  = 0.0;
}
