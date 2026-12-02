package com.cursospring.facturacion.infrastructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursospring.facturacion.application.usecase.in.AsientoUseCase;
import com.cursospring.facturacion.infrastructure.adapter.in.rest.dtos.AsientoRequestDto;

@RestController
@RequestMapping("asientos")
public class AsientoController {
	private final AsientoUseCase asientoUseCase;

	public AsientoController(AsientoUseCase asientoUseCase) {
		this.asientoUseCase = asientoUseCase;
	}

	@PostMapping
	public ResponseEntity<Void> registrarAsiento(@RequestBody AsientoRequestDto asientoRequestDto) {
		try {
			asientoUseCase.registrarAsiento(asientoRequestDto.producto(), asientoRequestDto.total());
			return ResponseEntity.status(HttpStatus.CREATED).build();
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
	}
}
