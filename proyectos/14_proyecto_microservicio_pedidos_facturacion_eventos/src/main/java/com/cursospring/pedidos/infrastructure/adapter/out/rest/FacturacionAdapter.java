package com.cursospring.pedidos.infrastructure.adapter.out.rest;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.cursospring.pedidos.application.usecase.out.FacturacionPort;
import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.infrastructure.adapter.out.rest.dtos.AsientoDto;

@Component
public class FacturacionAdapter implements FacturacionPort {

    private final RestClient restClient;

    public FacturacionAdapter(RestClient restClient) {

        this.restClient = restClient;
    }
    final String URL_FACTURACION="http://localhost:9001/asientos";
    @Override
    public void registrarFacturacion(Pedido pedido,Producto producto) {
    	var asientoDto=new AsientoDto(pedido.getIdPedido(),producto.getProducto(),pedido.getTotal());
        restClient.post()
                .uri(URL_FACTURACION)
                .contentType(MediaType.APPLICATION_JSON)
                .body(asientoDto)
                .retrieve()
                .toBodilessEntity();
    }
}
