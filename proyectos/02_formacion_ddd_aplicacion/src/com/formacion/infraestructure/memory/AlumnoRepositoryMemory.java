package com.formacion.infraestructure.memory;

import java.util.HashMap;
import java.util.Map;

import com.formacion.domain.model.Alumno;
import com.formacion.domain.repository.AlumnoRepository;

public class AlumnoRepositoryMemory implements AlumnoRepository {
    private final Map<Long, Alumno> alumnos = new HashMap<>();

    @Override
    public Alumno buscarPorId(Long id) {
        Alumno alumno = alumnos.get(id);

        if (alumno == null) {
            throw new IllegalArgumentException(
                "Alumno no encontrado: " + id
            );
        }

        return alumno;
    }

    @Override
    public void guardar(Alumno alumno) {
        alumnos.put(alumno.getId(), alumno);
    }

}
