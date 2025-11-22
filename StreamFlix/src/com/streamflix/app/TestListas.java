package com.streamflix.app;

import java.util.List;
import com.streamflix.dao.DAO;
import com.streamflix.model.Pelicula;

public class TestListas {

    public static void main(String[] args) {
        try {
            List<Pelicula> peliculas = new DAO().listarPeliculas();
            for (Pelicula p : peliculas) {
                System.out.println(p.getTitulo());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
