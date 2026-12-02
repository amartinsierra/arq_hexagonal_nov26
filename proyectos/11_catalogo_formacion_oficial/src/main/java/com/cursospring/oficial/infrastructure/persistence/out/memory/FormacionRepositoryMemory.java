package com.cursospring.oficial.infrastructure.persistence.out.memory;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.cursospring.oficial.domain.model.Formacion;
import com.cursospring.oficial.domain.repository.FormacionRepository;
@Repository
public class FormacionRepositoryMemory implements FormacionRepository{
	List<Formacion> lista=List.of(new Formacion(100,"Certificado en Java",80,true),
			new Formacion(200,"Certificado en Spring",60,true),
			new Formacion(300,"Ciberseguridad",100,false),
			new Formacion(400,"Aplicaciones IA con Python",70,false));

	@Override
	public List<Formacion> catalogo() {
		return lista;
	}
	
}
