package com.cursospring.facturacion.domain.model;

import java.time.LocalDateTime;

public class Asiento {
	private Integer idAsiento;
	private String producto;
	private Double factura;
	private LocalDateTime fechaRegistro;

	public Asiento(Integer idAsiento, String producto, Double factura, LocalDateTime fechaRegistro) {
		if (producto == null || producto.isBlank() || factura == null || factura <= 0) {
			throw new IllegalArgumentException("Valores no válidos");
		}
		this.idAsiento = idAsiento;
		this.producto = producto;
		this.factura = factura;
		this.fechaRegistro = fechaRegistro;
	}

	public Integer getIdAsiento() {
		return idAsiento;
	}

	public String getProducto() {
		return producto;
	}

	public Double getFactura() {
		return factura;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

}
