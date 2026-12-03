package com.pedidos.outbox.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    private String id;

    private String producto;

    private BigDecimal importe;

    private String estado;

    public Pedido() {
    }

    public Pedido(String id, String producto,
                  BigDecimal importe, String estado) {
        this.id = id;
        this.producto = producto;
        this.importe = importe;
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public String getProducto() {
        return producto;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public String getEstado() {
        return estado;
    }
}