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
import com.cursospring.pedidos.infrastructure.adapter.out.rest.FacturacionAdapter;

@Configuration
public class AppConfig {
	FacturacionAdapter facturacion;
	
	public AppConfig(FacturacionAdapter facturacion) {
		this.facturacion = facturacion;
	}

	@Bean
    public PedidoUseCase pedidosService(PedidoRepository pedidoRepository,
    		ProductoRepository productoRepository) {
        return new PedidoService(pedidoRepository,productoRepository,facturacion);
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
