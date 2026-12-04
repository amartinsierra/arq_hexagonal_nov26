package com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.mappers;

import com.cursospring.aulas.domain.model.Aula;
import com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.entities.AulaEntity;

public class EntityMapper {
	public static Aula toDomain(AulaEntity entity) {
		return new Aula(entity.getIdAula(),entity.getCapacidad(),entity.isOcupada()); 
	}
	public static AulaEntity toEntity(Aula aula) {
		return new AulaEntity(aula.getIdAula(),aula.getCapacidad(),aula.isOcupada()); 
	}
}
