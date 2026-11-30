package com.tienda.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Pedido {

    private final Long id;
    private final Long clienteId;
    private final LocalDateTime fecha;
    private final List<LineaPedido> lineas = new ArrayList<>();
    private EstadoPedido estado;

    private Pedido(Long id, Long clienteId) {
        this.id = Objects.requireNonNull(id);
        this.clienteId = Objects.requireNonNull(clienteId);
        this.fecha = LocalDateTime.now();
        this.estado = EstadoPedido.PENDIENTE;
    }

    /*
     * La creación pasa por este método para comprobar que el cliente
     * está habilitado para realizar pedidos.
     */
    public static Pedido crear(Long id, Cliente cliente) {
        Objects.requireNonNull(cliente, "El cliente es obligatorio");

        if (!cliente.estaActivo()) {
            throw new IllegalStateException("El cliente está desactivado");
        }

        return new Pedido(id, cliente.getId());
    }

    public void agregarProducto(Producto producto, int cantidad) {
        comprobarPendiente();
        Objects.requireNonNull(producto, "El producto es obligatorio");

        if (!producto.estaDisponible()) {
            throw new IllegalStateException("El producto no está disponible");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        lineas.stream()
                .filter(linea -> linea.getProductoId().equals(producto.getId()))
                .findFirst()
                .ifPresentOrElse(
                        linea -> linea.incrementarCantidad(cantidad),
                        () -> lineas.add(new LineaPedido(producto, cantidad))
                );
    }

    public void confirmar() {
        comprobarPendiente();

        if (lineas.isEmpty()) {
            throw new IllegalStateException("No se puede confirmar un pedido vacío");
        }

        estado = EstadoPedido.CONFIRMADO;
    }

    public void enviar() {
        if (estado != EstadoPedido.CONFIRMADO) {
            throw new IllegalStateException("Solo se pueden enviar pedidos confirmados");
        }
        estado = EstadoPedido.ENVIADO;
    }

    public void cancelar() {
        if (estado == EstadoPedido.ENVIADO) {
            throw new IllegalStateException("No se puede cancelar un pedido enviado");
        }
        if (estado == EstadoPedido.CANCELADO) {
            throw new IllegalStateException("El pedido ya está cancelado");
        }
        estado = EstadoPedido.CANCELADO;
    }

    public Dinero calcularTotal() {
        return lineas.stream()
                .map(LineaPedido::calcularImporte)
                .reduce(Dinero.euros("0.00"), Dinero::sumar);
    }

    private void comprobarPendiente() {
        if (estado != EstadoPedido.PENDIENTE) {
            throw new IllegalStateException("El pedido ya no admite modificaciones");
        }
    }

    public List<LineaPedido> getLineas() {
        return Collections.unmodifiableList(lineas);
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
}
