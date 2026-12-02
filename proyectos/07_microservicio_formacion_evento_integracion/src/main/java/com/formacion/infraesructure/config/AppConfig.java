package com.formacion.infraesructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.formacion.application.service.AlumnoService;
import com.formacion.application.service.CursoService;
import com.formacion.application.service.MatricularAlumnoService;
import com.formacion.application.usecase.in.AlumnoUseCase;
import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.application.usecase.in.MatricularAlumnoUseCase;
import com.formacion.domain.repository.AlumnoRepository;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.infraesructure.adapter.out.messaging.kafka.NotificadorReservaKafka;

@Configuration
public class AppConfig {
	NotificadorReservaKafka notificador;
	
	
	public AppConfig(NotificadorReservaKafka notificador) {
		this.notificador = notificador;
	}
	@Bean
	public AlumnoUseCase alumnosService(AlumnoRepository alumnoRepository) {
		return new AlumnoService(alumnoRepository);
	}
	@Bean
	public CursoUseCase cursosService(CursoRepository cursoRepository) {
		return new CursoService(cursoRepository);
	}
	@Bean
	public MatricularAlumnoUseCase matriculasService(AlumnoRepository alumnoRepository,CursoRepository cursoRepository,MatriculaRepository matriculaRepository) {
		return new MatricularAlumnoService(alumnoRepository, cursoRepository, matriculaRepository,notificador);
	}
}