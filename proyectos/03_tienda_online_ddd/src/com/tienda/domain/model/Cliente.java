package com.tienda.domain.model;

import java.util.Objects;

public class Cliente {

    private final Long id;
    private final String nombre;
    private String email;
    private boolean activo;

    public Cliente(Long id, String nombre, String email) {
    	if (id == null || nombre == null || email == null) {
            throw new IllegalArgumentException("Datos obligatorios");
        }
    	this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.activo = true;
    }

    public void desactivar() {
        activo = false;
    }

    public void activar() {
        activo = true;
    }

    public boolean estaActivo() {
        return activo;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

	public void setEmail(String email) {
		this.email = email;
	}
    
}
