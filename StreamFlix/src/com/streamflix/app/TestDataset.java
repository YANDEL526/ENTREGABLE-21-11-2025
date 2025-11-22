package com.streamflix.app;

import com.streamflix.util.DSUtil;

import weka.core.Instances;

public class TestDataset {
    public static void main(String[] args) {
        try {
            Instances data = new DSUtil().generarDataset();
            System.out.println(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
