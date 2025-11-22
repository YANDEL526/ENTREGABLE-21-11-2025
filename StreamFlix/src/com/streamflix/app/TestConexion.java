package com.streamflix.app;

import com.streamflix.dao.DAO;
import java.sql.ResultSet;

public class TestConexion {
    public static void main(String[] args) {
        try {
            ResultSet rs = new DAO().getPeliculas();
            while (rs.next()) {
                System.out.println("Pelicula: " + rs.getString("titulo"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
