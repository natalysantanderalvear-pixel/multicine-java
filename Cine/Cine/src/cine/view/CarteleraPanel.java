package cine.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import cine.model.Pelicula;

public class CarteleraPanel extends JPanel {
    
    public CarteleraPanel(ArrayList<Pelicula> peliculas) {
        setLayout(new GridLayout(0, 3, 10, 10)); // Filas dinámicas, 3 columnas
        
        for (Pelicula p : peliculas) {
            add(crearTarjetaPelicula(p));
        }
    }
    
    private JPanel crearTarjetaPelicula(Pelicula pelicula) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        
        JLabel imagen = new JLabel();
        try {
            ImageIcon icon = new ImageIcon("src/cine/view/" + pelicula.imagen);
            Image img = icon.getImage().getScaledInstance(150, 200, Image.SCALE_SMOOTH);
            imagen.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            imagen.setText("Sin imagen");
        }
        
        JLabel titulo = new JLabel(pelicula.titulo, JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        
        JLabel genero = new JLabel("Género: " + pelicula.genero, JLabel.CENTER);
        genero.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(titulo);
        infoPanel.add(genero);
        
        JButton btnComprar = new JButton("Comprar");
        btnComprar.setEnabled(pelicula.disponible);
        btnComprar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Comprando: " + pelicula.titulo);
        });
        
        panel.add(imagen, BorderLayout.CENTER);
        panel.add(infoPanel, BorderLayout.SOUTH);
        panel.add(btnComprar, BorderLayout.NORTH);
        
        return panel;
    }
}