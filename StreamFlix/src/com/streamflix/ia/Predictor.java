package com.streamflix.ia;

import java.util.ArrayList;
import java.util.List;

import com.streamflix.dao.DAO;
import com.streamflix.model.Pelicula;

import weka.classifiers.Classifier;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.SerializationHelper;
import weka.core.converters.ConverterUtils.DataSource;

public class Predictor {

    private Classifier modelo;
    private Instances estructura;

    public Predictor() throws Exception {

        // 1. Cargar el modelo entrenado
        modelo = (Classifier) SerializationHelper.read("modelo_recomendacion.model");

        // 2. Cargar la estructura del ARFF (sin datos)
        DataSource source = new DataSource("data_streamflix.arff");
        estructura = source.getDataSet();
        estructura.setClassIndex(2);
    }

    /**
     * Genera recomendaciones para un usuario
     */
    public List<String[]> generarRecomendaciones(int idUsuario) throws Exception {

        DAO dao = new DAO();
        List<Pelicula> peliculas = dao.listarPeliculas();
        List<String[]> recomendaciones = new ArrayList<>();

        for (Pelicula p : peliculas) {

            // Crear instancia vacía con la estructura correcta
            Instance inst = new DenseInstance(4);
            inst.setDataset(estructura);

            // ID Usuario
            inst.setValue(0, idUsuario);

            // ID Película
            inst.setValue(1, p.getId());

            // Rating (clase) se predice, se deja vacío
            inst.setMissing(2);

            // Género
            inst.setValue(3, p.getGenero());

            // Predecir rating esperado
            double pred = modelo.classifyInstance(inst);

            String ratingStr = estructura.classAttribute().value((int) pred);

            double score = Double.parseDouble(ratingStr);

            // Guardar en lista para la tabla
            recomendaciones.add(new String[]{
                    String.valueOf(p.getId()),
                    p.getTitulo(),
                    p.getGenero(),
                    String.valueOf(score)
            });
        }

        return recomendaciones;
    }
}
