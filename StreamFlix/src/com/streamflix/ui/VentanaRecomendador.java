package com.streamflix.ui;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.streamflix.dao.DAO;
import com.streamflix.ia.Predictor;

public class VentanaRecomendador extends JFrame {

    private JComboBox<Integer> comboUsuarios;
    private JTable tabla;

    public VentanaRecomendador() {
        setTitle("Sistema de Recomendación - StreamFlix");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        JLabel lbl = new JLabel("Seleccionar Usuario:");
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        panelSuperior.add(lbl);

        comboUsuarios = new JComboBox<>();

        try {
            DAO dao = new DAO();
            for (Integer id : dao.listarUsuariosIds()) {
                comboUsuarios.addItem(id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        panelSuperior.add(comboUsuarios);

        JButton btnReco = new JButton("Recomendar");
        btnReco.addActionListener(e -> generarRecomendacion());
        panelSuperior.add(btnReco);

        add(panelSuperior, BorderLayout.NORTH);

        tabla = new JTable();
        tabla.setModel(new DefaultTableModel(
                new Object[]{"ID Película", "Título", "Género", "Score"}, 0
        ));

        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void generarRecomendacion() {
        int idUsuario = (int) comboUsuarios.getSelectedItem();

        try {
            Predictor p = new Predictor();
            List<String[]> recomendaciones = p.generarRecomendaciones(idUsuario);

            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);

            for (String[] fila : recomendaciones) {
                model.addRow(fila);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new VentanaRecomendador().setVisible(true));
    }
}
