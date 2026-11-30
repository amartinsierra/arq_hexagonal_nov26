package com.tienda.domain.repository;

import com.tienda.domain.model.Pedido;
import java.util.Optional;

public interface PedidoRepository {
    Optional<Pedido> buscarPorId(Long id);
    void guardar(Pedido pedido);
}
