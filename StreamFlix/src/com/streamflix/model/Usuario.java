package com.streamflix.model;

public class Usuario {
    
    private int id;
    private String nombre;
    private int edad;
    private String generoPreferido;

    public Usuario(int id, String nombre, int edad, String generoPreferido) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.generoPreferido = generoPreferido;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getGeneroPreferido() {
        return generoPreferido;
    }
}
