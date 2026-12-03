package com.cursoarquitectura.pedidos.infraestructure.adapter.in.web;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cursoarquitectura.pedidos.application.port.in.PedidoUseCase;
import com.cursoarquitectura.pedidos.domain.model.Pedido;

import io.micrometer.observation.annotation.Observed;

@RestController
public class PedidoController {
	PedidoUseCase almacen;
	
	public PedidoController(PedidoUseCase almacen) {
		this.almacen = almacen;
	}

	@Observed(name = "pedido.consultar")
	@GetMapping(value="/pedidos",produces=MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Pedido>> recuperarPedidos() {
		return ResponseEntity.ok(almacen.recuperarPedidos());
	}
	
	
	@PostMapping(value="/pedido",consumes=MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Void> guardarPedido(@RequestBody Pedido pedido) {
		return almacen.altaPedido(pedido)?
				ResponseEntity.ok().build():
				ResponseEntity.badRequest().build();
		
	}
	
	@DeleteMapping(value="/pedido/{idPedido}")
	public ResponseEntity<Void> eliminarPorId(@PathVariable("idPedido") int idPedido) {	
		return almacen.eliminarPedido(idPedido)?
				ResponseEntity.ok().build():
				ResponseEntity.badRequest().build();
	}
}
