package com.cursospring.pedidos.api;

import com.cursospring.pedidos.domain.EstadoSaga;

public record PedidoResponse(String idSaga, String producto, double importe,
                             EstadoSaga estado, String detalle) {
}
