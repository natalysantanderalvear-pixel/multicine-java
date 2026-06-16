package cine.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import cine.model.Pelicula;
import cine.controller.CineController;
import java.io.File;

public class VentanaCine extends JFrame {
    private CineController controller;  // ✅ Usar controller
    private ArrayList<Pelicula> peliculas;
    private JComboBox<String> combo;
    private JLabel lblImagen, estado;
    private DefaultComboBoxModel<String> model;
    private JTextArea infoPelicula;
    private JPanel panelAsientos;
    private JButton[][] asientosBotones;
    private JLabel lblTotalPagar;
    
    private final Color COLOR_PRINCIPAL = new Color(30, 35, 55);
    private final Color COLOR_SECUNDARIO = new Color(128, 90, 213);
    private final Color COLOR_FONDO = new Color(240, 242, 255);
    private final Color COLOR_BOTON = new Color(63, 81, 181);
    private final Color COLOR_ASIENTO_LIBRE = new Color(66, 165, 245);
    private final Color COLOR_ASIENTO_SELECCIONADO = new Color(156, 39, 176);
    private final Color COLOR_ASIENTO_OCUPADO = new Color(123, 31, 162);
    
    public VentanaCine() {
        // ✅ Usar controller
        controller = new CineController();
        peliculas = controller.getPeliculas();
        
        setTitle("🎬 MULTICINE - Sistema de Ventas");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(COLOR_FONDO);
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_PRINCIPAL);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel titulo = new JLabel("🎬 MULTICINE");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setForeground(Color.WHITE);
        headerPanel.add(titulo, BorderLayout.WEST);
        
        JPanel headerButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        headerButtons.setOpaque(false);
        
        JButton btnAgregar = new JButton("➕ Agregar Película");
        btnAgregar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnAgregar.setBackground(COLOR_SECUNDARIO);
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btnAgregar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAgregar.addActionListener(e -> abrirFormularioAgregar());
        headerButtons.add(btnAgregar);
        
        JButton btnRefresh = new JButton("🔄 Actualizar");
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRefresh.setBackground(new Color(76, 175, 80));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btnRefresh.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRefresh.addActionListener(e -> actualizarListaPeliculas());
        headerButtons.add(btnRefresh);
        
        headerPanel.add(headerButtons, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);
        
        // Panel central
        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setBackground(COLOR_FONDO);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JPanel leftPanel = crearPanelIzquierdo();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        centerContainer.add(leftPanel, gbc);
        
        JPanel centerPanel = crearPanelCentral();
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        centerContainer.add(centerPanel, gbc);
        
        JPanel rightPanel = crearPanelDerecho();
        gbc.gridx = 2;
        gbc.weightx = 0.2;
        centerContainer.add(rightPanel, gbc);
        
        add(centerContainer, BorderLayout.CENTER);
        
        if (!peliculas.isEmpty()) {
            combo.setSelectedIndex(0);
        }
    }
    
    private JPanel crearPanelIzquierdo() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel lblSeleccion = new JLabel("🎥 SELECCIONAR PELÍCULA");
        lblSeleccion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSeleccion.setForeground(COLOR_PRINCIPAL);
        lblSeleccion.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblSeleccion);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        model = new DefaultComboBoxModel<>();
        combo = new JComboBox<>(model);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        combo.setBackground(Color.WHITE);
        combo.setMaximumSize(new Dimension(250, 35));
        combo.setAlignmentX(Component.CENTER_ALIGNMENT);
        actualizarComboPeliculas();
        panel.add(combo);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        estado = new JLabel("✅ DISPONIBLE");
        estado.setFont(new Font("Segoe UI", Font.BOLD, 16));
        estado.setForeground(new Color(76, 175, 80));
        estado.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(estado);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        lblImagen = new JLabel();
        lblImagen.setPreferredSize(new Dimension(220, 300));
        lblImagen.setMaximumSize(new Dimension(220, 300));
        lblImagen.setHorizontalAlignment(JLabel.CENTER);
        lblImagen.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        lblImagen.setBackground(Color.WHITE);
        lblImagen.setOpaque(true);
        lblImagen.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblImagen);
        
        combo.addActionListener(e -> cargarPeliculaSeleccionada());
        
        return panel;
    }
    
    private JPanel crearPanelCentral() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel lblInfo = new JLabel("📋 INFORMACIÓN DE LA PELÍCULA");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblInfo.setForeground(COLOR_PRINCIPAL);
        lblInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblInfo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        infoPelicula = new JTextArea(12, 30);
        infoPelicula.setEditable(false);
        infoPelicula.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoPelicula.setBackground(new Color(250, 250, 250));
        infoPelicula.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        JScrollPane scrollInfo = new JScrollPane(infoPelicula);
        scrollInfo.setMaximumSize(new Dimension(450, 250));
        scrollInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(scrollInfo);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JLabel lblAsientos = new JLabel("💺 SELECCIONE SUS ASIENTOS");
        lblAsientos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblAsientos.setForeground(COLOR_PRINCIPAL);
        lblAsientos.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblAsientos);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        panelAsientos = new JPanel(new GridLayout(5, 5, 10, 10));
        panelAsientos.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_SECUNDARIO, 2),
                "🎬 PANTALLA",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                COLOR_SECUNDARIO
            ),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panelAsientos.setBackground(new Color(255, 255, 240));
        panelAsientos.setMaximumSize(new Dimension(400, 300));
        panelAsientos.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        asientosBotones = new JButton[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                char fila = (char)('A' + i);
                String numAsiento = fila + "" + (j + 1);
                JButton seat = new JButton(numAsiento);
                seat.setFont(new Font("Segoe UI", Font.BOLD, 12));
                seat.setBackground(COLOR_ASIENTO_LIBRE);
                seat.setForeground(Color.WHITE);
                seat.setBorder(BorderFactory.createRaisedBevelBorder());
                seat.setCursor(new Cursor(Cursor.HAND_CURSOR));
                final int f = i, c = j;
                seat.addActionListener(e -> toggleAsiento(seat, f, c));
                asientosBotones[i][j] = seat;
                panelAsientos.add(seat);
            }
        }
        panel.add(panelAsientos);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        JPanel leyendaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        leyendaPanel.setBackground(Color.WHITE);
        leyendaPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        addLeyenda(leyendaPanel, COLOR_ASIENTO_LIBRE, "Disponible");
        addLeyenda(leyendaPanel, COLOR_ASIENTO_SELECCIONADO, "Seleccionado");
        addLeyenda(leyendaPanel, COLOR_ASIENTO_OCUPADO, "Ocupado");
        
        JLabel lblPrecio = new JLabel("💰 $12.00 por asiento");
        lblPrecio.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPrecio.setForeground(COLOR_SECUNDARIO);
        leyendaPanel.add(lblPrecio);
        
        panel.add(leyendaPanel);
        
        return panel;
    }
    
    private JPanel crearPanelDerecho() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(COLOR_PRINCIPAL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(Box.createVerticalGlue());
        
        JLabel lblTotalTexto = new JLabel("TOTAL A PAGAR");
        lblTotalTexto.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTotalTexto.setForeground(Color.WHITE);
        lblTotalTexto.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTotalTexto);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        lblTotalPagar = new JLabel("$0.00");
        lblTotalPagar.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTotalPagar.setForeground(COLOR_SECUNDARIO);
        lblTotalPagar.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTotalPagar);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JButton comprar = new JButton("COMPRAR BOLETOS");
        comprar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        comprar.setBackground(COLOR_BOTON);
        comprar.setForeground(Color.WHITE);
        comprar.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        comprar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        comprar.setAlignmentX(Component.CENTER_ALIGNMENT);
        comprar.addActionListener(e -> procesarCompra());
        panel.add(comprar);
        
        panel.add(Box.createVerticalGlue());
        
        return panel;
    }
    
    private void addLeyenda(JPanel panel, Color color, String texto) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        item.setBackground(Color.WHITE);
        JLabel colorBox = new JLabel("  ");
        colorBox.setBackground(color);
        colorBox.setOpaque(true);
        colorBox.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        colorBox.setPreferredSize(new Dimension(15, 15));
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        item.add(colorBox);
        item.add(label);
        panel.add(item);
    }
    
    private void cargarPeliculaSeleccionada() {
        int idx = combo.getSelectedIndex();
        if (idx >= 0 && idx < peliculas.size()) {
            Pelicula p = peliculas.get(idx);
            mostrarInfoPelicula(p);
            
            try {
                String rutaImagen = "src/cine/view/" + p.imagen;
                File archivoImagen = new File(rutaImagen);
                if (archivoImagen.exists()) {
                    ImageIcon icon = new ImageIcon(rutaImagen);
                    Image img = icon.getImage().getScaledInstance(200, 280, Image.SCALE_SMOOTH);
                    lblImagen.setIcon(new ImageIcon(img));
                    lblImagen.setText("");
                } else {
                    lblImagen.setIcon(null);
                    lblImagen.setText("📷 Sin imagen");
                }
            } catch (Exception ex) {
                lblImagen.setIcon(null);
                lblImagen.setText("❌ Error");
            }
            
            if (p.disponible) {
                estado.setText("✅ DISPONIBLE");
                estado.setForeground(new Color(76, 175, 80));
                habilitarAsientos(true);
            } else {
                estado.setText("❌ AGOTADO");
                estado.setForeground(Color.RED);
                habilitarAsientos(false);
            }
        }
    }
    
    private void toggleAsiento(JButton seat, int fila, int columna) {
        if (seat.getBackground() == COLOR_ASIENTO_LIBRE) {
            seat.setBackground(COLOR_ASIENTO_SELECCIONADO);
        } else if (seat.getBackground() == COLOR_ASIENTO_SELECCIONADO) {
            seat.setBackground(COLOR_ASIENTO_LIBRE);
        }
        actualizarTotal();
    }
    
    private void actualizarTotal() {
        int cantidad = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (asientosBotones[i][j].getBackground() == COLOR_ASIENTO_SELECCIONADO) {
                    cantidad++;
                }
            }
        }
        double total = cantidad * 12.0;
        lblTotalPagar.setText("$" + String.format("%.2f", total));
    }
    
    private int getCantidadAsientosSeleccionados() {
        int cantidad = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (asientosBotones[i][j].getBackground() == COLOR_ASIENTO_SELECCIONADO) {
                    cantidad++;
                }
            }
        }
        return cantidad;
    }
    
    private String getAsientosSeleccionados() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (asientosBotones[i][j].getBackground() == COLOR_ASIENTO_SELECCIONADO) {
                    char fila = (char)('A' + i);
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(fila).append(j + 1);
                }
            }
        }
        return sb.toString();
    }
    
    private void habilitarAsientos(boolean habilitar) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                asientosBotones[i][j].setEnabled(habilitar);
                if (habilitar && asientosBotones[i][j].getBackground() != COLOR_ASIENTO_SELECCIONADO) {
                    asientosBotones[i][j].setBackground(COLOR_ASIENTO_LIBRE);
                }
            }
        }
        if (!habilitar) {
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    asientosBotones[i][j].setBackground(Color.GRAY);
                }
            }
        }
        actualizarTotal();
    }
    
    private void mostrarInfoPelicula(Pelicula p) {
        StringBuilder info = new StringBuilder();
        info.append("─────────────────────────────────────────\n");
        info.append(String.format("  🎬 %-30s\n", p.titulo));
        info.append("─────────────────────────────────────────\n\n");
        info.append(String.format("  🎭 Género: %s\n", p.genero));
        info.append(String.format("  ⏱️ Duración: %s minutos\n", p.duracion));
        info.append(String.format("  🎥 Director: %s\n", p.director));
        info.append(String.format("  🔞 Clasificación: %s\n", p.clasificacion));
        info.append(String.format("  🗣️ Idioma: %s\n\n", p.idioma));
        info.append("  📝 SINOPSIS:\n");
        info.append("  ───────────────────────────────────────\n");
        String sinopsis = p.sinopsis;
        for (int i = 0; i < sinopsis.length(); i += 45) {
            int end = Math.min(i + 45, sinopsis.length());
            info.append("  ").append(sinopsis.substring(i, end)).append("\n");
        } 