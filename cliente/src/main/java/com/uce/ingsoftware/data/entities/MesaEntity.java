package com.uce.ingsoftware.data.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "mesas")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MesaEntity {
    
    @Id
    @GeneratedValue(strategy= jakarta.persistence.GenerationType.AUTO)
    @Column(name = "mesa_id")
    private String mesaId;

    @Column(name = "numero_mesa", unique = true, nullable = false)
    private int numeroMesa;

    @Column(name = "capacidad", nullable = false)
    private int capacidadMesa; // Validar RF-06

    private String ubicacion;




}
