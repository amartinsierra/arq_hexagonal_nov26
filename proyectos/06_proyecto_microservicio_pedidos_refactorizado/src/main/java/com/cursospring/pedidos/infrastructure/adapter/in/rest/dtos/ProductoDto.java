package com.cursospring.pedidos.infrastructure.adapter.in.rest.dtos;

public record ProductoDto(Integer codigoProducto, String nombre, 
	    double precio, int stock) {

	}
