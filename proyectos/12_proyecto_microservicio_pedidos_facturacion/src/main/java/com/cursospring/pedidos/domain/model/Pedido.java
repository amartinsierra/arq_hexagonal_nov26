package com.cursospring.pedidos.domain.model;

import java.time.LocalDateTime;

public class Pedido {
	private Integer idPedido;
	private Integer codigoProducto;
	private Integer unidades;
	private Double total;
	private LocalDateTime fechaPedido;
	public Pedido(Integer idPedido, Integer codigoProducto, Integer unidades, Double total, LocalDateTime fechaPedido) {
		if(idPedido==null || (unidades==null||unidades<0)){
			throw new IllegalArgumentException("Valores no válidos");
		}
		this.idPedido = idPedido;
		this.codigoProducto = codigoProducto;
		this.unidades = unidades;
		this.total = total;
		this.fechaPedido = fechaPedido;
	}
	public Pedido(Integer codigoProducto, Integer unidades, Double total, LocalDateTime fechaPedido) {
		if(unidades==null||unidades<0){
			throw new IllegalArgumentException("Valores no válidos");
		}
		
		this.codigoProducto = codigoProducto;
		this.unidades = unidades;
		this.total = total;
		this.fechaPedido = fechaPedido;
	}
	public Integer getIdPedido() {
		return idPedido;
	}
	
	public Integer getCodigoProducto() {
		return codigoProducto;
	}
	public void setCodigoProducto(Integer codigoProducto) {
		this.codigoProducto = codigoProducto;
	}
	public Integer getUnidades() {
		return unidades;
	}
	public void setUnidades(Integer unidades) {
		this.unidades = unidades;
	}
	public Double getTotal() {
		return total;
	}
	public void establecerTotal(Double precio) {
		this.total = precio*unidades;
	}
	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}
	public void setFechaPedido(LocalDateTime fechaPedido) {
		this.fechaPedido = fechaPedido;
	}
	
}
