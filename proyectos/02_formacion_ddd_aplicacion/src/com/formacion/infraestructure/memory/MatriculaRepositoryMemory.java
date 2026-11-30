package com.formacion.infraestructure.memory;

import java.util.HashMap;
import java.util.Map;

import com.formacion.domain.model.EstadoMatricula;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.MatriculaRepository;

public class MatriculaRepositoryMemory implements MatriculaRepository {
	private final Map<Long, Matricula> matriculas =new HashMap<>();

	@Override
	public Matricula buscarPorId(Long id) {
		Matricula matricula = matriculas.get(id);

		if (matricula == null) {
			throw new IllegalArgumentException(
					"Matrícula no encontrada: " + id
					);
		}

		return matricula;
	}

	@Override
	public boolean existeMatriculaActiva(
			Long alumnoId,
			Long cursoId) {

		return matriculas.values().stream()
				.anyMatch(m ->
				m.getAlumnoId().equals(alumnoId)
				&& m.getCursoId().equals(cursoId)
				&& m.getEstado() != EstadoMatricula.CANCELADA
						);
	}

	@Override
	public void guardar(Matricula matricula) {
		matriculas.put(matricula.getId(), matricula);
	}
}
