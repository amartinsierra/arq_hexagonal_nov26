package com.cursospring.pedidos.domain.model;

public class Producto {
	private final Integer codigoProducto;
	private String producto;
	private double precio;
	private int stock;
	public Producto(Integer codigoProducto, String producto, double precio, int stock) {
		super();
		this.codigoProducto = codigoProducto;
		this.producto = producto;
		this.precio = precio;
		this.stock = stock;
	}
	public String getProducto() {
		return producto;
	}
	public void setProducto(String producto) {
		this.producto = producto;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public int getStock() {
		return stock;
	}
	
	public Integer getCodigoProducto() {
		return codigoProducto;
	}
	public void actualizarStock(int unidades) {
		if(unidades<stock) {
			throw new IllegalArgumentException("No hay suficientes unidades en stock");
		}
		stock-=unidades;
	}
	
}
