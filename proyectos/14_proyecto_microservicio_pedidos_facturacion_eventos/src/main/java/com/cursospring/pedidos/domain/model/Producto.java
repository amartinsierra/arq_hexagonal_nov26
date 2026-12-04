package com.cursospring.pedidos.domain.model;

import java.util.ArrayList;
import java.util.List;

import com.cursospring.pedidos.domain.event.SinStockEvent;
import com.cursospring.pedidos.domain.event.SinStockObserver;

public class Producto {
	private final Integer codigoProducto;
	private String producto;
	private double precio;
	private int stock;
	private List<SinStockObserver> observers=new ArrayList<SinStockObserver>();
	public Producto(Integer codigoProducto, String producto, double precio, int stock) {
		super();
		this.codigoProducto = codigoProducto;
		this.producto = producto;
		this.precio = precio;
		this.stock = stock;
	}
	public void agregarObserver(SinStockObserver observer) {
		observers.add(observer);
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
		if(unidades>stock) {
			notificarObservers(new SinStockEvent(codigoProducto,unidades));
			throw new IllegalArgumentException("No hay suficientes unidades en stock");
		}
		stock-=unidades;
	}
	private void notificarObservers(SinStockEvent evt) {
		
		for(SinStockObserver obs:observers) {
			obs.handle(evt);
		}
	}
	
}
