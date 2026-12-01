package com.cursospringboot.init.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.cursospringboot.init.dao.PedidosDao;
import com.cursospringboot.init.model.Pedido;
@Service
public class PedidosServiceImpl implements PedidosService {
	@Autowired
	PedidosDao pedidosDao;

	@Override
	public List<Pedido> pedidos() {
		return pedidosDao.findAll();
	}

	@Override
	public boolean altaPedido(Pedido pedido) {
		pedido.setFechaPedido(LocalDateTime.now());
		try {			
			pedido.setTotal(pedido.getUnidades()*(Math.random()*10));
			pedidosDao.save(pedido);			
			return true;
		}catch(Exception ex) {
			ex.printStackTrace();
			return false;
		}
	}
	
}
