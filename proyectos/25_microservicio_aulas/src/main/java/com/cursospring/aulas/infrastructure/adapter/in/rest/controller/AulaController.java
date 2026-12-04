package com.cursospring.aulas.infrastructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursospring.aulas.application.service.AulaService;
import com.cursospring.aulas.infrastructure.adapter.in.rest.dtos.AulaRequestDto;
import com.cursospring.aulas.infrastructure.adapter.in.rest.dtos.AulaResponseDto;
@RequestMapping("aulas")
@RestController
public class AulaController {
	AulaService aulaService;

	public AulaController(AulaService aulaService) {
		this.aulaService = aulaService;
	}
	@PostMapping("reservar")
	public ResponseEntity<AulaResponseDto> reservar(@RequestBody AulaRequestDto dto) {
		try {
			int aula=aulaService.reservarAula(dto.capacidad());
			return ResponseEntity.ok(new AulaResponseDto(aula, "Reserva de aula completada"));
		}
		catch(Exception ex) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(new AulaResponseDto(0, "No se pudo realizar reserva"));
		}
	}
	@PostMapping("cancelar")
	public ResponseEntity<AulaResponseDto> cancelar(@RequestBody AulaRequestDto dto) {
		try {
			aulaService.cancelarReserva(dto.idAula());
			return ResponseEntity.ok(new AulaResponseDto(dto.idAula(), "Reserva de aula anulada"));
		}
		catch(Exception ex) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(new AulaResponseDto(dto.idAula(), "No se pudo cancelar reserva"));
		}
	}
}
