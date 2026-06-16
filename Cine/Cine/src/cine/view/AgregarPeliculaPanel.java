package cine.view;

import javax.swing.*;
import java.awt.*;
import cine.model.Pelicula;
import java.util.ArrayList;

public class AgregarPeliculaPanel extends JPanel {
    private ArrayList<Pelicula> listaPeliculas;
    private JTextField txtTitulo, txtGenero, txtClasificacion, txtImagen;
    private JTextArea txtSinopsis;
    private JCheckBox chkDisponible;
    
    public AgregarPeliculaPanel(ArrayList<Pelicula> lista) {
        this.listaPeliculas = lista;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        
        // Campos del formulario
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Título:"), gbc);
        gbc.gridx = 1;
        txtTitulo = new JTextField(20);
        add(txtTitulo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Género:"), gbc);
        gbc.gridx = 1;
        txtGenero = new JTextField(20);
        add(txtGenero, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Clasificación:"), gbc);
        gbc.gridx = 1;
        txtClasificacion = new JTextField(20);
        add(txtClasificacion, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Sinopsis:"), gbc);
        gbc.gridx = 1;
        txtSinopsis = new JTextArea(5,20);
        add(new JScrollPane(txtSinopsis), gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        add(new JLabel("Imagen (ruta):"), gbc);
        gbc.gridx = 1;
        txtImagen = new JTextField(20);
        add(txtImagen, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        add(new JLabel("Disponible:"), gbc);
        gbc.gridx = 1;
        chkDisponible = new JCheckBox();
        add(chkDisponible, gbc);
        
        // Botón guardar
        gbc.gridx = 1; gbc.gridy = 6;
        JButton btnGuardar = new JButton("Guardar Película");
        btnGuardar.addActionListener(e -> guardarPelicula());
        add(btnGuardar, gbc);
    }
    
    private void guardarPelicula() {
        Pelicula nueva = new Pelicula(
            txtTitulo.getText(),
            txtSinopsis.getText(),
            txtGenero.getText(),
            txtClasificacion.getText(),
            txtImagen.getText(),
            chkDisponible.isSelected()
        );
        listaPeliculas.add(nueva);
        JOptionPane.showMessageDialog(this, "Película agregada: " + nueva.titulo);
        limpiarCampos();
    }
    
    private void limpiarCampos() {
        txtTitulo.setText("");
        txtSinopsis.setText("");
        txtGenero.setText("");
        txtClasificacion.setText("");
        txtImagen.setText("");
        chkDisponible.setSelected(false);
    }
}