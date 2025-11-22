package com.streamflix.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import com.streamflix.model.Pelicula;
import com.streamflix.model.Usuario;
import com.streamflix.model.HistorialVisualizacion;


public class DAO {

    // Obtener todas las películas
    public ResultSet getPeliculas() throws SQLException {
        Connection cn = ConnectionFactory.getConnection();
        String sql = "SELECT * FROM peliculas";
        PreparedStatement ps = cn.prepareStatement(sql);
        return ps.executeQuery();
    }
    
    public List<Pelicula> listarPeliculas() throws SQLException {
        List<Pelicula> lista = new ArrayList<>();
        Connection cn = ConnectionFactory.getConnection();

        String sql = "SELECT * FROM peliculas";
        PreparedStatement ps = cn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Pelicula p = new Pelicula(
                rs.getInt("id_pelicula"),
                rs.getString("titulo"),
                rs.getString("genero"),
                rs.getString("portada")
            );
            lista.add(p);
        }
        return lista;
    }

    
    

    // Obtener todos los usuarios
    public ResultSet getUsuarios() throws SQLException {
        Connection cn = ConnectionFactory.getConnection();
        String sql = "SELECT * FROM usuarios";
        PreparedStatement ps = cn.prepareStatement(sql);
        return ps.executeQuery();
    }
    
    public List<Usuario> listarUsuarios() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        Connection cn = ConnectionFactory.getConnection();

        String sql = "SELECT * FROM usuarios";
        PreparedStatement ps = cn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Usuario u = new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getInt("edad"),
                rs.getString("genero_preferido")
            );
            lista.add(u);
        }
        return lista;
    }


    // Obtener historial para IA
    public ResultSet getHistorial() throws SQLException {
        Connection cn = ConnectionFactory.getConnection();
        String sql = "SELECT * FROM historial_visualizaciones";
        PreparedStatement ps = cn.prepareStatement(sql);
        return ps.executeQuery();
    }
    
    public List<HistorialVisualizacion> listarHistorial() throws SQLException {
        List<HistorialVisualizacion> lista = new ArrayList<>();
        Connection cn = ConnectionFactory.getConnection();

        String sql = "SELECT * FROM historial_visualizaciones";
        PreparedStatement ps = cn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            HistorialVisualizacion h = new HistorialVisualizacion(
                rs.getInt("id_historial"),
                rs.getInt("id_usuario"),
                rs.getInt("id_pelicula"),
                rs.getInt("rating"),
                rs.getDate("fecha")
            );
            lista.add(h);
        }
        return lista;
    }

    public List<Integer> listarUsuariosIds() throws SQLException {
        List<Integer> lista = new ArrayList<>();

        String sql = "SELECT id_usuario FROM usuarios";

        try (Connection cn = ConnectionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(rs.getInt("id_usuario"));
            }
        }

        return lista;
    }

    
}
