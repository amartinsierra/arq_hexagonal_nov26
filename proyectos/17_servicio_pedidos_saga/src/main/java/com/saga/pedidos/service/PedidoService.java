package com.saga.pedidos.service;



import java.util.UUID;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.saga.pedidos.model.PedidoResponse;

@Service
public class PedidoService {

    private final RestClient pagosClient;
    private final RestClient stockClient;

    public PedidoService(
            @Qualifier("pagosClient") RestClient pagosClient,
            @Qualifier("stockClient") RestClient stockClient) {

        this.pagosClient = pagosClient;
        this.stockClient = stockClient;
    }

    public PedidoResponse crearPedido(int pedido, int producto) {

       

        boolean pagoRealizado = false;

        System.out.println("Creando pedido: " + pedido);

        //pagos

        try {

            pagosClient.post()
                    .uri("/pagos/pagar?pedido={pedido}",pedido)              
                    .retrieve()
                    .toBodilessEntity();

            pagoRealizado = true;

           //stock

            stockClient.post()
                    .uri("/stock/reservar?producto="+producto)
                    .retrieve()
                    .toBodilessEntity();

            
            System.out.println("Pedido confirmado");

            return new PedidoResponse(
                    pedido,
                    "CONFIRMADO",
                    "Pedido procesado correctamente"
            );

        } catch (RestClientException ex) {

            System.out.println("Error en la Saga: " + ex.getMessage());

            // Compensación en caso de fallo y se haya pagado

            if (pagoRealizado) {

                try {

                    pagosClient.post()
                            .uri("/pagos/deshacer?pedido={pedido}",pedido)
                            .retrieve()
                            .toBodilessEntity();

                    System.out.println("Pago compensado");

                    return new PedidoResponse(
                            pedido,
                            "CANCELADO",
                            "Error en inventario. Dinero devuelto"
                    );

                } catch (RestClientException errorCompensacion) {

                    System.out.println(
                        "Error ejecutando la compensación"
                    );

                    return new PedidoResponse(
                            pedido,
                            "COMPENSACION_PENDIENTE",
                            "No se pudo devolver el dinero"
                    );
                }
            }

            return new PedidoResponse(
                    pedido,
                    "CANCELADO",
                    "No se pudo realizar el pago"
            );
        }
    }

    
}