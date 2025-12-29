package com.uce.ingsoftware.logic.usercases.administrador;

import org.springframework.stereotype.Service;

import com.uce.ingsoftware.data.entities.ClienteEntity;
import com.uce.ingsoftware.data.entities.MesaEntity;
import com.uce.ingsoftware.data.entities.ReservaEntity;
import com.uce.ingsoftware.data.repositories.ClienteRepository;
import com.uce.ingsoftware.data.repositories.MesaRepository;
import com.uce.ingsoftware.data.repositories.ReservaRepository;
import com.uce.ingsoftware.dto.ReservaRequestDTO;

import jakarta.transaction.Transactional;



@Service
public class MakeReservationUserCase {

    
    private final ReservaRepository reservaRepository;
    // Necesitaremos buscar la mesa por ID
    private final MesaRepository mesaRepository; 
    private final ClienteRepository clienteRepository;

    public MakeReservationUserCase(ReservaRepository reservaRepository, 
        MesaRepository mesaRepository,
        ClienteRepository clienteRepository) {
        this.reservaRepository = reservaRepository;
        this.mesaRepository = mesaRepository;
        this.clienteRepository = clienteRepository;
    }


    @Transactional
    public String execute(ReservaRequestDTO request) {
        // 1. Buscar o crear al cliente (RF-02) 
        ClienteEntity cliente = clienteRepository.findByEmail(request.email())
            .orElseGet(() -> clienteRepository.save(
                ClienteEntity.builder()
                    .nombre(request.nombreCliente())
                    .email(request.email())
                    .telefono(request.telefono())
                    .build()
            ));

        // 2. Validar disponibilidad de mesa (RF-06) [cite: 44, 59]
        MesaEntity mesa = mesaRepository.findById(request.mesaId())
            .orElseThrow(() -> new RuntimeException("La mesa no existe"));

        if (request.numeroComensales() > mesa.getCapacidadMesa()) {
            throw new RuntimeException("La mesa seleccionada es muy pequeña para " + request.numeroComensales() + " personas.");
        }

        // 3. Crear la reserva (CDU-05) [cite: 74]
        ReservaEntity reserva = ReservaEntity.builder()
                .cliente(cliente)
                .mesa(mesa)
                .fechaReserva(request.fecha())
                .horaReserva(request.hora())
                .numeroComesales(request.numeroComensales())
                .estadoReserva("PENDIENTE") // Flujo normal [cite: 74]
                .build();

        return reservaRepository.save(reserva).getReservaId();
    }
}
