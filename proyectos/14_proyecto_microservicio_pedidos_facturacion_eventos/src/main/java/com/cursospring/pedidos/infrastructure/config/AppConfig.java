package com.cursospring.pedidos.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import com.cursospring.pedidos.application.service.PedidoService;
import com.cursospring.pedidos.application.service.ProductoService;
import com.cursospring.pedidos.application.usecase.in.PedidoUseCase;
import com.cursospring.pedidos.application.usecase.in.ProductoUseCase;
import com.cursospring.pedidos.domain.repository.PedidoRepository;
import com.cursospring.pedidos.domain.repository.ProductoRepository;
import com.cursospring.pedidos.infrastructure.adapter.out.messaging.kafka.NotificadorKafka;
import com.cursospring.pedidos.infrastructure.adapter.out.rest.FacturacionAdapter;

@Configuration
public class AppConfig {
	FacturacionAdapter facturacion;
	NotificadorKafka notificador;
	public AppConfig(FacturacionAdapter facturacion,NotificadorKafka notificador) {
		this.facturacion = facturacion;
		this.notificador=notificador;
	}

	@Bean
    public PedidoUseCase pedidosService(PedidoRepository pedidoRepository,
    		ProductoRepository productoRepository) {
        return new PedidoService(pedidoRepository,productoRepository,facturacion,notificador);
    }
	
	@Bean
	public ProductoUseCase productosService(ProductoRepository productoRepository) {
		return new ProductoService(productoRepository);
	}
	
	@Bean
	public RestClient getClient() {
		return RestClient.create();
	}
}
