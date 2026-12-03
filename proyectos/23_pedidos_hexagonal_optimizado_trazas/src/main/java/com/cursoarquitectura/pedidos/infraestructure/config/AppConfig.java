package com.cursoarquitectura.pedidos.infraestructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cursoarquitectura.pedidos.application.port.in.PedidoUseCase;
import com.cursoarquitectura.pedidos.application.port.out.PedidoRepository;
import com.cursoarquitectura.pedidos.application.service.PedidoService;

@Configuration
public class AppConfig {
	 	@Bean
	    public PedidoUseCase pedidosService(PedidoRepository pedidoRepository) {
	        return new PedidoService(pedidoRepository);
	    }
}
