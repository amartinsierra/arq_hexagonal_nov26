package com.cursospring.pedidos.infrastructure.adapter.in.rest.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursospring.pedidos.application.usecase.in.PedidoUseCase;
import com.cursospring.pedidos.application.usecase.in.ProductoUseCase;
import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.infrastructure.adapter.in.rest.dtos.PedidoRequestDto;
import com.cursospring.pedidos.infrastructure.adapter.in.rest.dtos.PedidoResponseDto;
import com.cursospring.pedidos.infrastructure.adapter.in.rest.mappers.PedidoDtoMapper;
@CrossOrigin("*")
@RestController
@RequestMapping("pedidos")
public class PedidoController {
	    private final PedidoUseCase pedidoUseCase;
	    private final ProductoUseCase productoUseCase;
	    
	    public PedidoController(PedidoUseCase pedidoUseCase, 
	        ProductoUseCase productoUseCase) {
	        this.pedidoUseCase = pedidoUseCase;
	        this.productoUseCase = productoUseCase;
	    }

	    @PostMapping
	    public ResponseEntity<PedidoResponseDto> crearPedido(@RequestBody PedidoRequestDto pedidoRequestDto) {
	        Optional<Pedido> pedido = pedidoUseCase.realizarPedido(pedidoRequestDto.codigoProducto(),
	            pedidoRequestDto.unidades());
	        Optional<Producto> producto = productoUseCase.buscarProductoPorCodigo(pedidoRequestDto.codigoProducto());

	        PedidoResponseDto responseDto = PedidoDtoMapper.toDto(
	            pedido.get(), producto.get());
	        return ResponseEntity.ok(responseDto);
	    }

	    @GetMapping
	    public ResponseEntity<List<PedidoResponseDto>> obtenerPedidos() {
	        List<Pedido> pedidos = pedidoUseCase.recuperarPedidos();
	        List<PedidoResponseDto> responseDtos = pedidos.stream()
	            .map(pedido -> {
	                Optional<Producto> producto = productoUseCase.buscarProductoPorCodigo(pedido.getCodigoProducto());
	                return PedidoDtoMapper.toDto(pedido, producto.get());
	            })
	            .collect(Collectors.toList());
	        return ResponseEntity.ok(responseDtos);
	    }
}
