package com.formacion.application;

import com.formacion.domain.model.Alumno;
import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.AlumnoRepository;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.domain.service.MatriculacionService;

public class MatricularAlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;
    private final MatriculacionService matriculacionService;

    public MatricularAlumnoService(
            AlumnoRepository alumnoRepository,
            CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository,
            MatriculacionService matriculacionService) {

        this.alumnoRepository = alumnoRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
        this.matriculacionService = matriculacionService;
    }

    public void ejecutar(Long matriculaId,Long alumnoId,Long cursoId) {

        // 1. Recuperar los agregados necesarios
        Alumno alumno = alumnoRepository.buscarPorId(alumnoId);
        Curso curso = cursoRepository.buscarPorId(cursoId);

        // 2. Aplicar las reglas de negocio
        matriculacionService.validarYReservar(alumno, curso);

        // 3. Crear la matrícula
        Matricula matricula = new Matricula(
            matriculaId,
            alumno.getId(),
            curso.getId(),
            curso.getPrecio()
        );

        // 4. Guardar los cambios
        cursoRepository.guardar(curso);
        matriculaRepository.guardar(matricula);
    }
}
