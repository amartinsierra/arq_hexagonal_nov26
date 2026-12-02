package com.cursospring.facturacion.application.usecase.in;

import com.cursospring.facturacion.domain.model.Asiento;

public interface AsientoUseCase {
	Asiento registrarAsiento(String producto, Double total);
}
