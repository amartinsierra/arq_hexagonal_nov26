package com.formacion.application.service;

import java.util.Optional;

import com.formacion.application.communication.port.out.AulaPort;
import com.formacion.application.communication.port.out.ProfesorPort;
import com.formacion.application.communication.port.out.dtos.AulaResponse;
import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.domain.model.Curso;
import com.formacion.domain.repository.CursoRepository;

import io.micrometer.observation.annotation.Observed;

public class CursoService implements CursoUseCase {
	CursoRepository cursoRepository;
	AulaPort aulaPort;
	ProfesorPort profesorPort;
	

	public CursoService(CursoRepository cursoRepository, AulaPort aulaPort, ProfesorPort profesorPort) {
		this.cursoRepository = cursoRepository;
		this.aulaPort = aulaPort;
		this.profesorPort = profesorPort;
	}
	@Override
	public Long alta(Curso curso) {
		if (cursoRepository.buscarPorId(curso.getId())!=null) {
            throw new IllegalArgumentException(
                    "Ya existe un curso con ese id");
        }
		//orquestacion
        cursoRepository.guardar(curso);
        boolean aulaReservada=false;
        try {
	        AulaResponse response=aulaPort.reservar(curso.getPlazasDisponibles());
	        aulaReservada=true;
	        try {
	        	profesorPort.reservar(curso.getNombre());
	        }
	        catch(Exception ex) {
	        	if(aulaReservada) {
	        		aulaPort.cancelar(response.idAula());
	        		cursoRepository.anular(curso);
	        	}
	        }
        }catch(Exception ex) {
        	cursoRepository.anular(curso);
        }
        return curso.getId();
	}
	@Observed(name = "cursos.buscar")
	@Override
	public Optional<Curso> buscar(Long id) {
		return Optional.of(cursoRepository.buscarPorId(id));
	}

}
