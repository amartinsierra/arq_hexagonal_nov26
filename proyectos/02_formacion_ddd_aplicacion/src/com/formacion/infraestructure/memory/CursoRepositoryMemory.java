package com.formacion.infraestructure.memory;

import java.util.HashMap;
import java.util.Map;

import com.formacion.domain.model.Curso;
import com.formacion.domain.repository.CursoRepository;

public class CursoRepositoryMemory implements CursoRepository {
	   private final Map<Long, Curso> cursos = new HashMap<>();

	    @Override
	    public Curso buscarPorId(Long id) {
	        Curso curso = cursos.get(id);

	        if (curso == null) {
	            throw new IllegalArgumentException(
	                "Curso no encontrado: " + id
	            );
	        }

	        return curso;
	    }

	    @Override
	    public void guardar(Curso curso) {
	        cursos.put(curso.getId(), curso);
	    }
}
