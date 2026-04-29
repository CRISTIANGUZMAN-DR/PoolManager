package com.cguzman.apps.billar_service.dto;


import com.cguzman.apps.billar_service.model.Product;
import lombok.*;


@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsumoResponse {
    private Long id;
    private Integer cantidad;
    private Long sesionId;
    private Product product;
    private Double total;
}
