package com.cursoarquitectura.pedidos.infraestructure.adapter.out.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepositoryJpa extends JpaRepository<PedidoEntity, Integer> {

}
