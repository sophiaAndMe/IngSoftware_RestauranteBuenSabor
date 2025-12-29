package com.uce.ingsoftware.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uce.ingsoftware.data.entities.MesaEntity;

@Repository
public interface  MesaRepository extends JpaRepository<MesaEntity, Long> {

    // ¡Listo! Ya tienes métodos como save(), findAll(), deleteById(), etc.
    
}
