package com.cursospringboot.init.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.PedidoEntity;
import com.cursospringboot.init.service.PedidosService;
@CrossOrigin("*")
@RestController
public class PedidosController {
	PedidosService pedidosService;

	public PedidosController(PedidosService pedidosService) {
		this.pedidosService = pedidosService;
	}
	@GetMapping(value="pedidos")
	public ResponseEntity<List<PedidoEntity>> pedidos(){
		return ResponseEntity.ok(pedidosService.pedidos());
	}
	@PostMapping(value="pedidos")
	public ResponseEntity<Void> altaPedido(@RequestBody PedidoEntity pedido) {
		if(pedidosService.altaPedido(pedido)) {
			return  ResponseEntity.ok().build();
		}else {
			return new ResponseEntity<>(HttpStatus.CONFLICT);
		}
	}
}
