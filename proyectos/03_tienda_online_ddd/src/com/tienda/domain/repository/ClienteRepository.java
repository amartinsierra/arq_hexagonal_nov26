package com.tienda.domain.repository;

import com.tienda.domain.model.Cliente;
import java.util.Optional;

public interface ClienteRepository {
    Optional<Cliente> buscarPorId(Long id);
    void guardar(Cliente cliente);
}
