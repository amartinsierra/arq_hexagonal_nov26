package com.formacion.application;

import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.domain.service.MatriculacionService;

public class CancelarMatriculaService {
    private final MatriculaRepository matriculaRepository;
    private final CursoRepository cursoRepository;
    private final MatriculacionService matriculacionService;

    public CancelarMatriculaService(
            MatriculaRepository matriculaRepository,
            CursoRepository cursoRepository,
            MatriculacionService matriculacionService) {

        this.matriculaRepository = matriculaRepository;
        this.cursoRepository = cursoRepository;
        this.matriculacionService = matriculacionService;
    }

    public void ejecutar(Long matriculaId) {

        Matricula matricula =
            matriculaRepository.buscarPorId(matriculaId);

        Curso curso =
            cursoRepository.buscarPorId(matricula.getCursoId());

        matriculacionService.cancelar(matricula, curso);

        matriculaRepository.guardar(matricula);
        cursoRepository.guardar(curso);
    }
}
