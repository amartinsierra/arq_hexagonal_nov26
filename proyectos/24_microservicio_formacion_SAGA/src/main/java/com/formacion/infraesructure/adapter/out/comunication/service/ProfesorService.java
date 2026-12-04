package com.formacion.infraesructure.adapter.out.comunication.service;

import org.springframework.web.client.RestClient;

import com.formacion.application.communication.port.out.ProfesorPort;
import com.formacion.application.communication.port.out.dtos.ProfesorResponse;
import com.formacion.infraesructure.adapter.out.comunication.dtos.ProfesorRequestDto;

public class ProfesorService implements ProfesorPort {
	RestClient restClient;
	private final String URL="http://localhost:8002/profesores/";
	public ProfesorService(RestClient restClient) {
		this.restClient = restClient;
	}
	
	@Override
	public ProfesorResponse reservar(String curso) {
		return restClient.post()
		.uri(URL+"contratar")
		.body(new ProfesorRequestDto(0,curso))
		.retrieve()
		.body(ProfesorResponse.class);
	}
	@Override
	public ProfesorResponse cancelar(int idProfesor) {
		return restClient.post()
		.uri(URL+"cancelar")
		.body(new ProfesorRequestDto(idProfesor,null))
		.retrieve()
		.body(ProfesorResponse.class);
	}
}
