package com.streamflix.ia;

import java.io.File;

import weka.classifiers.trees.J48;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.classifiers.Evaluation;
import weka.core.SerializationHelper;

import java.util.Random;

public class ModeloRecomendacion {

    private J48 arbol;

    // ⬅️ ESTE MÉTODO AHORA DEVUELVE EL DATASET
    public Instances entrenarModelo() throws Exception {

        // 1. Cargar el dataset
        DataSource source = new DataSource("data_streamflix.arff");
        Instances data = source.getDataSet();
        data.setClassIndex(2); // rating

        // 2. Crear el árbol J48
        arbol = new J48();
        arbol.setUnpruned(false);
        arbol.setConfidenceFactor(0.25f);

        // 3. Entrenar
        arbol.buildClassifier(data);

        System.out.println("Modelo entrenado correctamente.");

        return data;
    }

    public void evaluarModelo(Instances data) throws Exception {

        J48 model = new J48();
        model.buildClassifier(data);

        Evaluation evaluation = new Evaluation(data);

        // ❌ No usar cross validation porque hay muy pocas instancias
        evaluation.evaluateModel(model, data);

        System.out.println("=== Evaluación del modelo (sin cross validation) ===");
        System.out.println(evaluation.toSummaryString());
        System.out.println("Kappa: " + evaluation.kappa());
        System.out.println("Accuracy: " + evaluation.pctCorrect());
    }



    public void guardarModelo() throws Exception {
        SerializationHelper.write("modelo_recomendacion.model", arbol);
        System.out.println("Modelo guardado como 'modelo_recomendacion.model'");
    }
}

