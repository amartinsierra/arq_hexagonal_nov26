package com.cursospringboot.init.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cursospringboot.init.model.Producto;

public interface ProductosDao extends JpaRepository<Producto, Integer>{

}
