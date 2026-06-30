package com.example.PaseoAPP.validadores.validadoresImpl;

import com.example.PaseoAPP.modelos.Reserva;
import com.example.PaseoAPP.validadores.IValidadorReserva;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class ValidadorReservaImpl implements IValidadorReserva {
    @Override
    public void validarReserva(Reserva datos) {
        if(datos.getFecha() == null || datos.getFecha().isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fecha de la reserva no puede enviarse vacia");
        }
        if(datos.getTiempo() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El tiempo de la reserva no puede enviarse vacio");
        }
    }

    @Override
    public void validarModificacionReserva(Reserva datos) {
        if(datos.getFecha() == null || datos.getFecha().isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Revisa la fecha ingresada");
        }
        if(datos.getTiempo() == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Revisa el tiempo ingresado");
        }
    }
}
