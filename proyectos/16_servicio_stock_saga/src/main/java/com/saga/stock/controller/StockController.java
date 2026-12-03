package com.saga.stock.controller;

import java.util.HashSet;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("stock")
public class StockController {
	private Set<Integer> productosStock=new HashSet<>(Set.of(10,20,30));
	@PostMapping("reservar")
	public ResponseEntity<Void> realizarReserva(@RequestParam int producto){
		//acciones de pago
		if(!productosStock.contains(producto)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
		
		return ResponseEntity.ok().build();
	}
	
}
