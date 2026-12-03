package com.cursospring.pedidos.domain;

public enum EstadoSaga {
    PENDIENTE_PAGO,
    PENDIENTE_RESERVA,
    PENDIENTE_DEVOLUCION,
    CONFIRMADO,
    CANCELADO,
    ERROR_DEVOLUCION
}
