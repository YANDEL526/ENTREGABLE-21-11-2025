package com.streamflix.app;

import com.streamflix.ia.ModeloRecomendacion;
import weka.core.Instances;

public class TestEntrenamiento {
    public static void main(String[] args) {
        try {
            ModeloRecomendacion m = new ModeloRecomendacion();

            // ENTRENAR Y OBTENER EL DATASET
            Instances data = m.entrenarModelo();

            // EVALUAR MODELO CON EL DATASET
            m.evaluarModelo(data);

            // GUARDAR MODELO FINAL
            m.guardarModelo();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
