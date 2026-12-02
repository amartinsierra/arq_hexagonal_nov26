package com.cursospring.oficial.infrastructure.web.in.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursospring.oficial.application.usecase.CatalogoUseCase;
import com.cursospring.oficial.domain.model.Formacion;

@RestController
public class FormacionController {
	CatalogoUseCase service;
	
	public FormacionController(CatalogoUseCase service) {
		this.service = service;
	}

	@GetMapping("formacion")
	public List<Formacion> listaCursos(){
		return service.catalogo();
	}

}
