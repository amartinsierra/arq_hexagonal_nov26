package com.cursospring.oficial.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cursospring.oficial.application.service.CatalogoService;
import com.cursospring.oficial.application.usecase.CatalogoUseCase;
import com.cursospring.oficial.domain.repository.FormacionRepository;
@Configuration
public class AppConfig {
	@Bean
	public CatalogoUseCase catalogo(FormacionRepository repository) {
		return new CatalogoService(repository);
	}
}
