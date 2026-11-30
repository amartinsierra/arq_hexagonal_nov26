package com.tienda.domain.repository;

import com.tienda.domain.model.Producto;
import java.util.Optional;

public interface ProductoRepository {
    Optional<Producto> buscarPorId(Long id);
    void guardar(Producto producto);
}
