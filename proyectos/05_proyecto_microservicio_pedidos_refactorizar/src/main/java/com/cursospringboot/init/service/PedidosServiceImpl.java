package com.cursospringboot.init.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cursospringboot.init.dao.PedidosDao;
import com.cursospringboot.init.dao.ProductosDao;
import com.cursospringboot.init.model.Pedido;
import com.cursospringboot.init.model.Producto;
@Service
public class PedidosServiceImpl implements PedidosService {
	@Autowired
	PedidosDao pedidosDao;
	@Autowired
	ProductosDao productosDao;
	@Override
	public List<Pedido> pedidos() {
		return pedidosDao.findAll();
	}

	@Override
	public boolean altaPedido(Pedido pedido) {
		pedido.setFechaPedido(LocalDateTime.now());
		try {	
			Producto producto=productosDao.findById(pedido.getCodigoProducto()).get();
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
