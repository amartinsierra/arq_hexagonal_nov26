package com.cursospring.pedidos.application.usecase.out;

import com.cursospring.pedidos.domain.model.Pedido;
import com.cursospring.pedidos.domain.model.Producto;

public interface FacturacionPort {
	void registrarFacturacion(Pedido pedido,Producto producto);
}
