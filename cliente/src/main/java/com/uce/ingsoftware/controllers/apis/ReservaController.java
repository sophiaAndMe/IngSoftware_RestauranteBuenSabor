package com.uce.ingsoftware.controllers.apis;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uce.ingsoftware.dto.ReservaRequestDTO;
import com.uce.ingsoftware.logic.usercases.administrador.MakeReservationUserCase;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final MakeReservationUserCase makeReservationUserCase;

    public ReservaController(MakeReservationUserCase makeReservationUseCase) {
        this.makeReservationUserCase = makeReservationUseCase;
    }

    @PostMapping
    public String crear(@RequestBody ReservaRequestDTO request) {
        return makeReservationUserCase.execute(request);
    }
}