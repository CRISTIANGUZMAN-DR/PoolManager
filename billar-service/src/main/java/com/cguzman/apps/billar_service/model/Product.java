package com.cguzman.apps.billar_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private double precio;

    @OneToMany(mappedBy = "product")
    @JsonIgnore
    private List<Consumo> consumos = new ArrayList<>();

    public void addConsumo(Consumo consumo){
        this.getConsumos().add(consumo);
        consumo.setProduct(this);
    }
}
