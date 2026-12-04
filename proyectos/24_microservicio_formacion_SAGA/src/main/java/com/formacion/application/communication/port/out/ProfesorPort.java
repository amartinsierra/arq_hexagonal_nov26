package com.formacion.application.communication.port.out;

import com.formacion.application.communication.port.out.dtos.ProfesorResponse;

public interface ProfesorPort {

	ProfesorResponse reservar(String curso);

	ProfesorResponse cancelar(int idProfesor);

}