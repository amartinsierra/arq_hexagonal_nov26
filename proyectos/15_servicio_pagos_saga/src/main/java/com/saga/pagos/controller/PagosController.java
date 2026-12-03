package com.saga.pagos.controller;

import java.util.HashSet;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pagos")
public class PagosController {
	private Set<Integer> pedidosPagados=new HashSet<>();
	@PostMapping("pagar")
	public ResponseEntity<Void> realizarPago(@RequestParam int pedido){
		//acciones de pago
		pedidosPagados.add(pedido);
		return ResponseEntity.ok().build();
	}
	@PostMapping("deshacer")
	public ResponseEntity<Void> devolverPago(@RequestParam int pedido){
		//acciones de devolución
		pedidosPagados.remove(pedido);
		return ResponseEntity.ok().build();
	}
	@GetMapping("realizados")
	public ResponseEntity<Set<Integer>> realizados(){
		return ResponseEntity.ok(pedidosPagados);
	}
}
