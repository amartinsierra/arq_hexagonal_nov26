package com.cursospring.aulas.domain.repository;

import java.util.Optional;

import com.cursospring.aulas.domain.model.Aula;

public interface AulaRepository {
	Optional<Aula> buscarPorId(int id);
	Optional<Aula> buscarPorDisponibilidad(int capacidad);
	Integer guardar(Aula aula);
}
