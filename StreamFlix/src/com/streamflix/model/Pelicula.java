package com.streamflix.model;

public class Pelicula {

    private int id;
    private String titulo;
    private String genero;
    private String portada;

    public Pelicula(int id, String titulo, String genero, String portada) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.portada = portada;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public String getPortada() {
        return portada;
    }
}
