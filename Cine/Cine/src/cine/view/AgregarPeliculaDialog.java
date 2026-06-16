package cine.view;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import cine.model.Pelicula;
import java.util.function.Consumer;

public class AgregarPeliculaDialog extends JDialog {
    private JTextField txtTitulo, txtDuracion, txtDirector;
    private JComboBox<String> cbGenero, cbClasificacion, cbIdioma;
    private JTextArea txtSinopsis;
    private JCheckBox chkDisponible;
    private JLabel lblImagenPreview;
    private String rutaImagen = "";
    private Consumer<Pelicula> onPeliculaAgregada;  // ✅ Cambiado a Consumer
    
    private String[] generos = {"Acción", "Aventura", "Comedia", "Drama", "Terror", 
                                "Ciencia Ficción", "Romance", "Animación", "Documental"};
    private String[] clasificaciones = {"AA", "A", "B", "B15", "C", "D"};
    private String[] idiomas = {"Español", "Inglés", "Subtitulada", "Doblada"};
    
    // ✅ Constructor con Consumer
    public AgregarPeliculaDialog(JFrame parent, Consumer<Pelicula> onPeliculaAgregada) {
        super(parent, "Agregar Nueva Película", true);
        this.onPeliculaAgregada = onPeliculaAgregada;
        initUI();
    }
    
    private void initUI() {
        setSize(550, 700);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int row = 0;
        
        // Título
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Título:*", gbc);
        gbc.gridx = 1;
        txtTitulo = new JTextField(20);
        mainPanel.add(txtTitulo, gbc);
        row++;
        
        // Género
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Género/Categoría:*", gbc);
        gbc.gridx = 1;
        cbGenero = new JComboBox<>(generos);
        cbGenero.setEditable(true);
        mainPanel.add(cbGenero, gbc);
        row++;
        
        // Duración
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Duración (minutos):", gbc);
        gbc.gridx = 1;
        txtDuracion = new JTextField("120", 20);
        mainPanel.add(txtDuracion, gbc);
        row++;
        
        // Director
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Director:", gbc);
        gbc.gridx = 1;
        txtDirector = new JTextField(20);
        mainPanel.add(txtDirector, gbc);
        row++;
        
        // Clasificación
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Clasificación:", gbc);
        gbc.gridx = 1;
        cbClasificacion = new JComboBox<>(clasificaciones);
        mainPanel.add(cbClasificacion, gbc);
        row++;
        
        // Idioma
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Idioma:", gbc);
        gbc.gridx = 1;
        cbIdioma = new JComboBox<>(idiomas);
        mainPanel.add(cbIdioma, gbc);
        row++;
        
        // Sinopsis
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Sinopsis:", gbc);
        gbc.gridx = 1;
        txtSinopsis = new JTextArea(4, 20);
        txtSinopsis.setLineWrap(true);
        txtSinopsis.setWrapStyleWord(true);
        JScrollPane scrollSinopsis = new JScrollPane(txtSinopsis);
        scrollSinopsis.setPreferredSize(new Dimension(300, 80));
        mainPanel.add(scrollSinopsis, gbc);
        row++;
        
        // Imagen
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Imagen:", gbc);
        gbc.gridx = 1;
        JPanel imgPanel = new JPanel(new BorderLayout(5, 5));
        JButton btnSeleccionarImagen = new JButton("📁 Seleccionar Imagen");
        lblImagenPreview = new JLabel("No imagen seleccionada", JLabel.CENTER);
        lblImagenPreview.setPreferredSize(new Dimension(150, 150));
        lblImagenPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblImagenPreview.setBackground(Color.WHITE);
        lblImagenPreview.setOpaque(true);
        
        btnSeleccionarImagen.addActionListener(e -> seleccionarImagen());
        
        imgPanel.add(btnSeleccionarImagen, BorderLayout.NORTH);
        imgPanel.add(lblImagenPreview, BorderLayout.CENTER);
        mainPanel.add(imgPanel, gbc);
        row++;
        
        // Disponible
        gbc.gridx = 0; gbc.gridy = row;
        addLabel(mainPanel, "Disponible:", gbc);
        gbc.gridx = 1;
        chkDisponible = new JCheckBox("Sí", true);
        mainPanel.add(chkDisponible, gbc);
        row++;
        
        // Botones
        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnGuardar = new JButton("💾 Guardar Película");
        JButton btnCancelar = new JButton("❌ Cancelar");
        
        btnGuardar.setBackground(new Color(76, 175, 80));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnCancelar.setBackground(new Color(244, 67, 54));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 12));
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnGuardar.addActionListener(e -> guardarPelicula());
        btnCancelar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        mainPanel.add(buttonPanel, gbc);
        
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private void addLabel(JPanel panel, String texto, GridBagConstraints gbc) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(new Color(30, 35, 55));
        panel.add(label, gbc);
    }
    
    private void seleccionarImagen() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File("src/cine/view/"));
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Imágenes (jpg, jpeg, png, gif)", "jpg", "jpeg", "png", "gif");
        fileChooser.setFileFilter(filter);
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivoOrigen = fileChooser.getSelectedFile();
            try {
                String nombreArchivo = archivoOrigen.getName();
                File destino = new File("src/cine/view/" + nombreArchivo);
                
                // Crear directorio si no existe
                destino.getParentFile().mkdirs();
                
                Files.copy(archivoOrigen.toPath(), destino.toPath(), 
                          StandardCopyOption.REPLACE_EXISTING);
                rutaImagen = nombreArchivo;
                
                ImageIcon icon = new ImageIcon(destino.getPath());
                Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                lblImagenPreview.setIcon(new ImageIcon(img));
                lblImagenPreview.setText("");
                lblImagenPreview.setHorizontalAlignment(JLabel.CENTER);
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error al copiar imagen: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void guardarPelicula() {
        // Validaciones
        if (txtTitulo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El título es obligatorio", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            txtTitulo.requestFocus();
            return;
        }
        
        if (txtSinopsis.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "La sinopsis es obligatoria", 
                "Validación", JOptionPane.WARNING_MESSAGE);
            txtSinopsis.requestFocus();
            return;
        }
        
        // ✅ Crear película
        Pelicula nuevaPelicula = new Pelicula(
            txtTitulo.getText().trim(),
            txtSinopsis.getText().trim(),
            (String) cbGenero.getSelectedItem(),
            (String) cbClasificacion.getSelectedItem(),
            rutaImagen.isEmpty() ? "default.jpg" : rutaImagen,
            chkDisponible.isSelected(),
            txtDuracion.getText().trim().isEmpty() ? "120" : txtDuracion.getText().trim(),
            txtDirector.getText().trim().isEmpty() ? "No especificado" : txtDirector.getText().trim(),
            (String) cbIdioma.getSelectedItem()
        );
        
        // ✅ Llamar al Consumer con la película
        if (onPeliculaAgregada != null) {
            onPeliculaAgregada.accept(nuevaPelicula);
        }
        
        JOptionPane.showMessageDialog(this, 
            "✅ ¡Película agregada exitosamente!\n\n" +
            "📌 Título: " + nuevaPelicula.titulo + "\n" +
            "🎭 Género: " + nuevaPelicula.genero + "\n" +
            "⏱️ Duración: " + nuevaPelicula.duracion + " min",
            "Éxito", JOptionPane.INFORMATION_MESSAGE);
        
        dispose();
    }
}