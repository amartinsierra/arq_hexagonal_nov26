package com.formacion.application.communication.port.out;

import com.formacion.application.communication.port.out.dtos.AulaResponse;

public interface AulaPort {

	AulaResponse reservar(int capacidad);

	AulaResponse cancelar(int idAula);

}