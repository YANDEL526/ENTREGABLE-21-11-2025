package com.streamflix.util;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.streamflix.dao.DAO;
import com.streamflix.model.HistorialVisualizacion;
import com.streamflix.model.Pelicula;

import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instances;
import weka.core.converters.ArffSaver;

public class DSUtil {

    public Instances generarDataset() throws Exception {

        // 1. Obtener los datos desde PostgreSQL
        DAO dao = new DAO();
        List<HistorialVisualizacion> historial = dao.listarHistorial();
        List<Pelicula> peliculas = dao.listarPeliculas();

        // 2. Crear atributos del dataset
        ArrayList<Attribute> atributos = new ArrayList<>();

        // id_usuario como número
        atributos.add(new Attribute("id_usuario"));

        // id_pelicula como número
        atributos.add(new Attribute("id_pelicula"));

        // rating como atributo nominal (J48 no acepta números)
        ArrayList<String> ratings = new ArrayList<>();
        ratings.add("1");
        ratings.add("2");
        ratings.add("3");
        ratings.add("4");
        ratings.add("5");

        atributos.add(new Attribute("rating", ratings));


        // género de la película (atributo nominal)
        ArrayList<String> generos = new ArrayList<>();
        for (Pelicula p : peliculas) {
            if (!generos.contains(p.getGenero())) {
                generos.add(p.getGenero());
            }
        }
        atributos.add(new Attribute("genero", generos));

        // 3. Crear dataset vacío
        Instances data = new Instances("dataset_streamflix", atributos, 0);

        // Establecer variable objetivo (rating)
        data.setClassIndex(2);

        // 4. Llenar el dataset
        for (HistorialVisualizacion h : historial) {
            DenseInstance instancia = new DenseInstance(atributos.size());

            instancia.setValue(atributos.get(0), h.getIdUsuario());
            instancia.setValue(atributos.get(1), h.getIdPelicula());
            instancia.setValue(atributos.get(2), String.valueOf(h.getRating()));


            // Buscar película para obtener el género
            String genero = "";
            for (Pelicula p : peliculas) {
                if (p.getId() == h.getIdPelicula()) {
                    genero = p.getGenero();
                    break;
                }
            }
            instancia.setValue(atributos.get(3), genero);

            data.add(instancia);
        }

        // 5. Guardar en archivo ARFF
        ArffSaver saver = new ArffSaver();
        saver.setInstances(data);
        saver.setFile(new File("data_streamflix.arff"));
        saver.writeBatch();

        System.out.println("Dataset generado correctamente.");
        System.out.println("Filas: " + data.numInstances());
        System.out.println("Columnas: " + data.numAttributes());

        return data;
    }
}
