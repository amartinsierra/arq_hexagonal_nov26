package com.tienda.domain.model;

import java.util.Objects;

public class Producto {

    private final Long id;
    private final String nombre;
    private Dinero precio;
    private boolean disponible;

    public Producto(Long id, String nombre, Dinero precio) {
        this.id = Objects.requireNonNull(id);
        this.nombre = Objects.requireNonNull(nombre);
        cambiarPrecio(precio);
        this.disponible = true;
    }

    public void cambiarPrecio(Dinero nuevoPrecio) {
        Objects.requireNonNull(nuevoPrecio);
        if (nuevoPrecio.cantidad().signum() <= 0) {
            throw new IllegalArgumentException("El precio debe ser positivo");
        }
        this.precio = nuevoPrecio;
    }

    public void desactivar() {
        disponible = false;
    }

    public void activar() {
        disponible = true;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Dinero getPrecio() {
        return precio;
    }
}
