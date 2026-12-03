package com.cursoarquitectura.pedidos.infraestructure.adapter.out.persistence.jdbc;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.cursoarquitectura.pedidos.application.port.out.PedidoRepository;
import com.cursoarquitectura.pedidos.domain.model.Pedido;
//@Repository

public class PedidoAdapterJdbc implements PedidoRepository {
	JdbcTemplate template; 
	public PedidoAdapterJdbc(JdbcTemplate template) {
		this.template = template;
	}
	@Override
	public void savePedido(Pedido con) {
		template.update("insert into pedido (producto,categoria,precio) values(?,?,?)", 
				con.getProducto(),
				con.getCategoria(),
				con.getPrecio());

	}

	@Override
	public List<Pedido> getAllPedidos() {
		String sql="select * from pedidos";
		return template.query(sql, (r,f)->new Pedido(r.getInt("idPedido"),
				r.getString("categoria"),
				r.getDouble("precio"),
				r.getString("producto")));
	}

	@Override
	public void deleteById(int idPedido) {
		String sql="delete from pedidos where idPedido=?";
		template.update(sql, idPedido);	

	}

	@Override
	public Pedido findById(int idPedido) {
		String sql="select * from pedidos where idPedido=?";
		List<Pedido> pedidos= template.query(sql, (r,f)->new Pedido(r.getInt("idPedido"),
				r.getString("categoria"),
				r.getDouble("precio"),
				r.getString("producto")));
		return pedidos.size()>0?pedidos.get(0):null;
	}

}
