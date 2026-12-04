package com.cursospring.pedidos.domain.event;

public record SinStockEvent(int idProducto, int cantidad) {

}
