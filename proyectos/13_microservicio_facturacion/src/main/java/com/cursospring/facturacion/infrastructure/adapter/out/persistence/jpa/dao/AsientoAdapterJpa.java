package com.cursospring.facturacion.infrastructure.adapter.out.persistence.jpa.dao;

import org.springframework.stereotype.Repository;

import com.cursospring.facturacion.domain.model.Asiento;
import com.cursospring.facturacion.domain.repository.AsientoRepository;
import com.cursospring.facturacion.infrastructure.adapter.out.persistence.jpa.entities.AsientoEntity;

@Repository
public class AsientoAdapterJpa implements AsientoRepository {
	private final AsientoRepositoryJpa asientoRepositoryJpa;

	public AsientoAdapterJpa(AsientoRepositoryJpa asientoRepositoryJpa) {
		this.asientoRepositoryJpa = asientoRepositoryJpa;
	}

	@Override
	public Asiento guardarAsiento(Asiento asiento) {
		return toDomain(asientoRepositoryJpa.save(toEntity(asiento)));
	}

	private AsientoEntity toEntity(Asiento asiento) {
		return new AsientoEntity(asiento.getIdAsiento(), asiento.getProducto(), asiento.getFactura(),
				asiento.getFechaRegistro());
	}

	private Asiento toDomain(AsientoEntity entity) {
		return new Asiento(entity.getIdAsiento(), entity.getProducto(), entity.getFactura(),
				entity.getFechaRegistro());
	}

}
