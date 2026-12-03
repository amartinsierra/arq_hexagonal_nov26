package com.saga.pedidos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.saga.pedidos.model.PedidoResponse;
import com.saga.pedidos.service.PedidoService;

@RestController
@RequestMapping("pedidos")
public class PedidosController {
	private final PedidoService pedidoService;

    public PedidosController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }
    @PostMapping("procesar")
	public ResponseEntity<PedidoResponse> procesar(@RequestParam int pedido,@RequestParam int producto) {
		
		return ResponseEntity.ok(pedidoService.crearPedido(pedido,producto));
	    
	        
	  
	}
}
