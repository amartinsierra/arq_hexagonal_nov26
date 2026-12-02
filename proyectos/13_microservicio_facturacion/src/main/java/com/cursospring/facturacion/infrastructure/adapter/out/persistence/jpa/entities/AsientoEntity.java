package com.cursospring.facturacion.infrastructure.adapter.out.persistence.jpa.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "asientos")
public class AsientoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idAsiento;
	private String producto;
	private Double factura;
	private LocalDateTime fechaRegistro;

	public AsientoEntity() {
	}

	public AsientoEntity(Integer idAsiento, String producto, Double factura, LocalDateTime fechaRegistro) {
		this.idAsiento = idAsiento;
		this.producto = producto;
		this.factura = factura;
		this.fechaRegistro = fechaRegistro;
	}

	public Integer getIdAsiento() {
		return idAsiento;
	}

	public void setIdAsiento(Integer idAsiento) {
		this.idAsiento = idAsiento;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Double getFactura() {
		return factura;
	}

	public void setFactura(Double factura) {
		this.factura = factura;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

}
