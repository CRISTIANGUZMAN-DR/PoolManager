package com.cguzman.apps.billar_service.dto;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsumoRequest {

    private Integer cantidad;

    @NotNull
    private Long sesionId;
    @NotNull
    private Long productId;
}
