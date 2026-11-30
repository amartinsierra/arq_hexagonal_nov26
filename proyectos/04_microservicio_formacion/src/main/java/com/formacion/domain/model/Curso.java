package com.formacion.domain.model;

public class Curso {
	private final Long id;
	private String nombre;
	private Dinero precio;
	private int plazasDisponibles;
    public Curso(Long id,String nombre,Dinero precio,int plazasDisponibles) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID no válido");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                "El nombre es obligatorio"
            );
        }

        if (plazasDisponibles < 0) {
            throw new IllegalArgumentException(
                "Las plazas no pueden ser negativas"
            );
        }

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.plazasDisponibles = plazasDisponibles;
    }
    //método de negocio
    public void reservarPlaza() {

        if (plazasDisponibles <= 0) {
            throw new IllegalStateException(
                "No hay plazas disponibles"
            );
        }

        plazasDisponibles--;
    }

    public void liberarPlaza() {
        plazasDisponibles++;
    }

    public boolean tienePlazasDisponibles() {
        return plazasDisponibles > 0;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Dinero getPrecio() {
        return precio;
    }

    public int getPlazasDisponibles() {
        return plazasDisponibles;
    }	
}
