package com.formacion.infraesructure.adapter.out.comunication.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.formacion.application.communication.port.out.AulaPort;
import com.formacion.application.communication.port.out.dtos.AulaResponse;
import com.formacion.infraesructure.adapter.out.comunication.dtos.AulaRequestDto;

@Service
public class AulaService implements AulaPort {
	RestClient restClient;
	private final String URL="http://localhost:8001/aulas/";
	public AulaService(RestClient restClient) {
		this.restClient = restClient;
	}
	
	@Override
	public AulaResponse reservar(int capacidad) {
		return restClient.post()
		.uri(URL+"reservar")
		.body(new AulaRequestDto(0,capacidad))
		.retrieve()
		.body(AulaResponse.class);
	}
	@Override
	public AulaResponse cancelar(int idAula) {
		return restClient.post()
		.uri(URL+"cancelar")
		.body(new AulaRequestDto(idAula,0))
		.retrieve()
		.body(AulaResponse.class);
	}

}
