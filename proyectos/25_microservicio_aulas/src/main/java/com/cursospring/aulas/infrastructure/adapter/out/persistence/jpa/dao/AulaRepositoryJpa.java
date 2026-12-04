package com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cursospring.aulas.infrastructure.adapter.out.persistence.jpa.entities.AulaEntity;

public interface AulaRepositoryJpa extends JpaRepository<AulaEntity,Integer>{
	Optional<AulaEntity> findFirstByOcupadaFalseAndCapacidadLessThan(int capacidad);
}
