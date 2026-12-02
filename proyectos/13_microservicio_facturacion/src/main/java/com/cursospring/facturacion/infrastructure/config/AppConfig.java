package com.cursospring.facturacion.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cursospring.facturacion.application.service.AsientoService;
import com.cursospring.facturacion.application.usecase.in.AsientoUseCase;
import com.cursospring.facturacion.domain.repository.AsientoRepository;

@Configuration
public class AppConfig {
	@Bean
	public AsientoUseCase asientoService(AsientoRepository asientoRepository) {
		return new AsientoService(asientoRepository);
	}
}
