package com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.ProductoEntity;

public interface ProductoRepositoryJpa extends JpaRepository<ProductoEntity, Integer>{

}
