package com.cursospring.oficial.application.service;

import java.util.List;

import com.cursospring.oficial.application.usecase.CatalogoUseCase;
import com.cursospring.oficial.domain.model.Formacion;
import com.cursospring.oficial.domain.repository.FormacionRepository;

public class CatalogoService implements CatalogoUseCase {
	FormacionRepository formacionRepository;
	

	public CatalogoService(FormacionRepository formacionRepository) {
		this.formacionRepository = formacionRepository;
	}


	@Override
	public List<Formacion> catalogo() {
		return formacionRepository.catalogo();
	}

}
