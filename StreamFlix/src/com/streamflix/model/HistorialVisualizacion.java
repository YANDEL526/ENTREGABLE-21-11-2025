package com.streamflix.model;

import java.sql.Date;

public class HistorialVisualizacion {

    private int id;
    private int idUsuario;
    private int idPelicula;
    private int rating;
    private Date fecha;

    public HistorialVisualizacion(int id, int idUsuario, int idPelicula, int rating, Date fecha) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idPelicula = idPelicula;
        this.rating = rating;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public int getRating() {
        return rating;
    }

    public Date getFecha() {
        return fecha;
    }
}
