package com.tienda.infrastructure.memory;

import com.tienda.domain.model.Producto;
import com.tienda.domain.repository.ProductoRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ProductoRepositoryMemory implements ProductoRepository {

    private final Map<Long, Producto> datos = new HashMap<>();

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public void guardar(Producto producto) {
        datos.put(producto.getId(), producto);
    }
}
