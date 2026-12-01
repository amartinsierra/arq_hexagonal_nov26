package com.cursospring.pedidos.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cursospring.pedidos.application.service.PedidoService;
import com.cursospring.pedidos.application.service.ProductoService;
import com.cursospring.pedidos.application.usecase.in.PedidoUseCase;
import com.cursospring.pedidos.application.usecase.in.ProductoUseCase;
import com.cursospring.pedidos.domain.repository.PedidoRepository;
import com.cursospring.pedidos.domain.repository.ProductoRepository;

@Configuration
public class AppConfig {
	@Bean
    public PedidoUseCase pedidosService(PedidoRepository pedidoRepository,
    		ProductoRepository productoRepository) {
        return new PedidoService(pedidoRepository,productoRepository);
    }
	
	@Bean
	public ProductoUseCase productosService(ProductoRepository productoRepository) {
		return new ProductoService(productoRepository);
	}
}
