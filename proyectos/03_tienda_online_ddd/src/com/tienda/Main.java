package com.tienda;

import com.tienda.domain.model.*;
import com.tienda.domain.repository.*;
import com.tienda.infrastructure.memory.*;

public class Main {

    public static void main(String[] args) {

        ClienteRepository clientes = new ClienteRepositoryMemory();
        ProductoRepository productos = new ProductoRepositoryMemory();
        PedidoRepository pedidos = new PedidoRepositoryMemory();

        Cliente cliente = new Cliente(1L, "Ana López", "ana@correo.es");
        Producto teclado = new Producto(10L, "Teclado", Dinero.euros("30.00"));
        Producto raton = new Producto(11L, "Ratón", Dinero.euros("20.00"));

        clientes.guardar(cliente);
        productos.guardar(teclado);
        productos.guardar(raton);

        // Crear pedido: la raíz comprueba que el cliente está activo.
        Pedido pedido = Pedido.crear(1001L, clientes.buscarPorId(1L).orElseThrow());

        // Añadir productos. El mismo producto se acumula en una única línea.
        pedido.agregarProducto(productos.buscarPorId(10L).orElseThrow(), 2);
        pedido.agregarProducto(productos.buscarPorId(11L).orElseThrow(), 1);
        pedido.agregarProducto(productos.buscarPorId(10L).orElseThrow(), 1);

        pedidos.guardar(pedido);

        System.out.println("Pedido: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getClienteId());
        System.out.println("Estado: " + pedido.getEstado());

        for (LineaPedido linea : pedido.getLineas()) {
            System.out.println(
                    linea.getNombreProducto()
                    + " | cantidad: " + linea.getCantidad()
                    + " | precio: " + linea.getPrecioUnitario()
                    + " | importe: " + linea.calcularImporte()
            );
        }

        System.out.println("Total: " + pedido.calcularTotal());

        pedido.confirmar();
        pedidos.guardar(pedido);

        System.out.println("Estado después de confirmar: " + pedido.getEstado());

        // Cambiar el precio del catálogo no modifica el precio guardado en el pedido.
        teclado.cambiarPrecio(Dinero.euros("45.00"));
        productos.guardar(teclado);

        System.out.println("Total después de cambiar el precio del catálogo: "
                + pedido.calcularTotal());

        pedido.enviar();
        pedidos.guardar(pedido);

        System.out.println("Estado final: " + pedido.getEstado());
    }
}
