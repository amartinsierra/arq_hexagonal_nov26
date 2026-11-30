package com.formacion.application;

import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.MatriculaRepository;

public class ConfirmarMatriculaService {

    private final MatriculaRepository matriculaRepository;

    public ConfirmarMatriculaService(MatriculaRepository matriculaRepository) {

        this.matriculaRepository = matriculaRepository;
    }

    public void ejecutar(Long matriculaId) {

        Matricula matricula =
            matriculaRepository.buscarPorId(matriculaId);

        matricula.confirmar();

        matriculaRepository.guardar(matricula);
    }
}
