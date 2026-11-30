package com.tienda.infrastructure.memory;

import com.tienda.domain.model.Cliente;
import com.tienda.domain.repository.ClienteRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ClienteRepositoryMemory implements ClienteRepository {

    private final Map<Long, Cliente> datos = new HashMap<>();

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public void guardar(Cliente cliente) {
        datos.put(cliente.getId(), cliente);
    }
}
