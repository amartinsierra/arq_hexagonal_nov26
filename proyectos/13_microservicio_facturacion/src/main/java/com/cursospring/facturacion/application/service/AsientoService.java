package com.cursospring.facturacion.application.service;

import java.time.LocalDateTime;

import com.cursospring.facturacion.application.usecase.in.AsientoUseCase;
import com.cursospring.facturacion.domain.model.Asiento;
import com.cursospring.facturacion.domain.repository.AsientoRepository;

public class AsientoService implements AsientoUseCase {

	private final AsientoRepository asientoRepository;

	public AsientoService(AsientoRepository asientoRepository) {
		this.asientoRepository = asientoRepository;
	}

	@Override
	public Asiento registrarAsiento(String producto, Double total) {
		Asiento asiento = new Asiento(null, producto, total, LocalDateTime.now());
		return asientoRepository.guardarAsiento(asiento);
	}

}
