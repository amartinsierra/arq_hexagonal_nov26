package com.tienda.infrastructure.memory;

import com.tienda.domain.model.Pedido;
import com.tienda.domain.repository.PedidoRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PedidoRepositoryMemory implements PedidoRepository {

    private final Map<Long, Pedido> datos = new HashMap<>();

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public void guardar(Pedido pedido) {
        datos.put(pedido.getId(), pedido);
    }
}
