package com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.mapper;

import org.springframework.stereotype.Component;

import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.PedidoEntity;
import com.cursospring.pedidos.infrastructure.adapter.out.persistence.jpa.entities.ProductoEntity;

@Component
public class MapperEntities {
	public Pedido entityToPedido(PedidoEntity pedido) {
		return new Pedido(pedido.getIdPedido(),pedido.getCodigoProducto(),pedido.getUnidades(),pedido.getTotal(),pedido.getFechaPedido());
		
	}
	public PedidoEntity pedidoToEntity(Pedido pedido) {
		return new PedidoEntity(pedido.getIdPedido(),pedido.getCodigoProducto(),pedido.getUnidades(),pedido.getTotal(),pedido.getFechaPedido());
		
	}
	
	public Producto entityToProducto(ProductoEntity producto) {
		return new Producto(producto.getCodigoProducto(),producto.getProducto(),producto.getPrecio(),producto.getStock());
	}
	public ProductoEntity productoToEntity(Producto producto) {
		return new ProductoEntity(producto.getCodigoProducto(),producto.getProducto(),producto.getPrecio(),producto.getStock());
	}
}
