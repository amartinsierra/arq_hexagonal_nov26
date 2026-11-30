package com.tienda.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Dinero(BigDecimal cantidad) {

    public Dinero {
        Objects.requireNonNull(cantidad, "La cantidad es obligatoria");
        cantidad = cantidad.setScale(2, RoundingMode.HALF_UP);

        if (cantidad.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El importe no puede ser negativo");
        }
    }

    public static Dinero euros(String cantidad) {
        return new Dinero(new BigDecimal(cantidad));
    }

    public Dinero sumar(Dinero otro) {
        return new Dinero(cantidad.add(otro.cantidad));
    }

    public Dinero multiplicar(int unidades) {
        if (unidades < 0) {
            throw new IllegalArgumentException("Las unidades no pueden ser negativas");
        }
        return new Dinero(cantidad.multiply(BigDecimal.valueOf(unidades)));
    }

    @Override
    public String toString() {
        return cantidad.toPlainString() + " €";
    }
}
