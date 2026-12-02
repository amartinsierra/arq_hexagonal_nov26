package com.cursospring.facturacion.infrastructure.adapter.out.persistence.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cursospring.facturacion.infrastructure.adapter.out.persistence.jpa.entities.AsientoEntity;

public interface AsientoRepositoryJpa extends JpaRepository<AsientoEntity, Integer> {

}
