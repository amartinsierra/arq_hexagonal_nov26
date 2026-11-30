package com.formacion;

import java.math.BigDecimal;

import com.formacion.application.CancelarMatriculaService;
import com.formacion.application.ConfirmarMatriculaService;
import com.formacion.application.MatricularAlumnoService;
import com.formacion.domain.model.Alumno;
import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Dinero;
import com.formacion.domain.model.Email;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.AlumnoRepository;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.domain.service.MatriculacionService;
import com.formacion.infraestructure.memory.AlumnoRepositoryMemory;
import com.formacion.infraestructure.memory.CursoRepositoryMemory;
import com.formacion.infraestructure.memory.MatriculaRepositoryMemory;

public class Main {

	public static void main(String[] args) {
        // 1. Crear repositorios
        AlumnoRepository alumnoRepository =
            new AlumnoRepositoryMemory();

        CursoRepository cursoRepository =
            new CursoRepositoryMemory();

        MatriculaRepository matriculaRepository =
            new MatriculaRepositoryMemory();

        // 2. Crear el Domain Service
        MatriculacionService domainService =
            new MatriculacionService(matriculaRepository);

        // 3. Crear los Application Services
        MatricularAlumnoService matricularAlumno =
            new MatricularAlumnoService(
                alumnoRepository,
                cursoRepository,
                matriculaRepository,
                domainService
            );

        ConfirmarMatriculaService confirmarMatricula =
            new ConfirmarMatriculaService(matriculaRepository);

        CancelarMatriculaService cancelarMatricula =
            new CancelarMatriculaService(
                matriculaRepository,
                cursoRepository,
                domainService
            );

        // 4. Crear los datos iniciales
        Alumno alumno = new Alumno(
            1L,
            "Juan García",
            new Email("juan@gmail.com"),
            true
        );

        Curso curso = new Curso(
            10L,
            "Spring Boot",
            new Dinero(
                new BigDecimal("250.00"),
                "EUR"
            ),
            2
        );

        alumnoRepository.guardar(alumno);
        cursoRepository.guardar(curso);

        // 5. Matricular al alumno
        matricularAlumno.ejecutar(100L, 1L, 10L);

        System.out.println("Matrícula creada");

        Matricula matricula =
            matriculaRepository.buscarPorId(100L);

        System.out.println("Estado: " + matricula.getEstado());

        System.out.println(
            "Plazas disponibles: " + curso.getPlazasDisponibles()
        );

        // 6. Intentar una matrícula duplicada
        try {
            matricularAlumno.ejecutar(101L, 1L, 10L);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 7. Confirmar la matrícula
        confirmarMatricula.ejecutar(100L);

        System.out.println(
            "Estado después de confirmar: "
            + matricula.getEstado()
        );

        // 8. Cancelar la matrícula
        cancelarMatricula.ejecutar(100L);

        System.out.println(
            "Estado después de cancelar: "
            + matricula.getEstado()
        );

        System.out.println(
            "Plazas disponibles después de cancelar: "
            + curso.getPlazasDisponibles()
        );

	}

}
