package com.uce.ingsoftware.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uce.ingsoftware.data.entities.ReservaEntity;

@Repository
public interface ReservaRepository extends JpaRepository<ReservaEntity, Long> {

    // ¡Listo! Ya tienes métodos como save(), findAll(), deleteById(), etc.
    
}
