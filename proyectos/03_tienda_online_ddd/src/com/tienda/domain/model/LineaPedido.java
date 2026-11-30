package com.tienda.domain.model;

import java.util.Objects;
import java.util.UUID;

/*
 * Entidad interna del agregado Pedido.
 * Su constructor y sus operaciones de modificación no son públicos:
 * Pedido controla su creación y modificación.
 */
public class LineaPedido {

    private final UUID id;
    private final Long productoId;
    private final String nombreProducto;
    private final Dinero precioUnitario;
    private int cantidad;

    LineaPedido(Producto producto, int cantidad) {
        this.id = UUID.randomUUID();
        this.productoId = producto.getId();
        this.nombreProducto = producto.getNombre();
        this.precioUnitario = producto.getPrecio();
        cambiarCantidadInicial(cantidad);
    }

    private void cambiarCantidadInicial(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        this.cantidad = cantidad;
    }

    void incrementarCantidad(int cantidadAdicional) {
        if (cantidadAdicional <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        this.cantidad += cantidadAdicional;
    }

    public Dinero calcularImporte() {
        return precioUnitario.multiplicar(cantidad);
    }

    public UUID getId() {
        return id;
    }

    public Long getProductoId() {
        return productoId;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public Dinero getPrecioUnitario() {
        return precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }
}
