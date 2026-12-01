package com.cursospringboot.init.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cursospringboot.init.model.Pedido;

public interface PedidosDao extends JpaRepository<Pedido, Integer> {

}
