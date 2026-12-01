package com.cursospringboot.init.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.dao.PedidoRepositoryJpa;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.dao.ProductoRepositoryJpa;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.PedidoEntity;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.ProductoEntity;
@Service
public class PedidosServiceImpl implements PedidosService {
	@Autowired
	PedidoRepositoryJpa pedidosDao;
	@Autowired
	ProductoRepositoryJpa productosDao;
	@Override
	public List<PedidoEntity> pedidos() {
		return pedidosDao.findAll();
	}

	@Override
	public boolean altaPedido(PedidoEntity pedido) {
		pedido.setFechaPedido(LocalDateTime.now());
		try {	
			ProductoEntity producto=productosDao.findById(pedido.getCodigoProducto()).get();
			pedido.setTotal(pedido.getUnidades()*producto.getPrecio());
			pedidosDao.save(pedido);
			producto.setStock(producto.getStock()-pedido.getUnidades());
			return true;
		}catch(Exception ex) {
			ex.printStackTrace();
			return false;
		}
	}
	
}
