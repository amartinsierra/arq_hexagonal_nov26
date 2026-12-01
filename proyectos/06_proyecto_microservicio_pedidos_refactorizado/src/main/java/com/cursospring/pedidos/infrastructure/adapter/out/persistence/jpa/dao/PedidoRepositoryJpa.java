package com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.PedidoEntity;

public interface PedidoRepositoryJpa extends JpaRepository<PedidoEntity, Integer> {

}
