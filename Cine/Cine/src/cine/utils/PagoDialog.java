package cine.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class PagoDialog extends JDialog {
    private double total;
    private String pelicula;
    private String asientos;
    private boolean pagoCompletado = false;
    private JTextField txtMontoPagado;
    private JComboBox<String> cbMetodoPago;
    
    private String[] metodosPago = {"Efectivo", "Tarjeta Débito", "Tarjeta Crédito"};
    
    public PagoDialog(JFrame parent, double total, String pelicula, String asientos) {
        super(parent, "💰 Pago - MULTICINE", true);
        this.total = total;
        this.pelicula = pelicula;
        this.asientos = asientos;
        
        setSize(450, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel titulo = new JLabel("COMPLETAR PAGO");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titulo);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Resumen
        JPanel resumenPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        resumenPanel.setBorder(BorderFactory.createTitledBorder("📋 Resumen"));
        resumenPanel.add(new JLabel("🎬 Película:"));
        resumenPanel.add(new JLabel(pelicula));
        resumenPanel.add(new JLabel("💺 Asientos:"));
        resumenPanel.add(new JLabel(asientos));
        resumenPanel.add(new JLabel("💰 Total:"));
        JLabel lblTotal = new JLabel("$" + total);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(new Color(76, 175, 80));
        resumenPanel.add(lblTotal);
        mainPanel.add(resumenPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Método de pago
        JPanel metodoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        metodoPanel.setBorder(BorderFactory.createTitledBorder("💳 Método de Pago"));
        metodoPanel.add(new JLabel("Método:"));
        cbMetodoPago = new JComboBox<>(metodosPago);
        metodoPanel.add(cbMetodoPago);
        mainPanel.add(metodoPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Monto (solo para efectivo)
        JPanel montoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        montoPanel.setBorder(BorderFactory.createTitledBorder("💵 Monto"));
        montoPanel.add(new JLabel("Monto con que paga:"));
        txtMontoPagado = new JTextField(10);
        montoPanel.add(txtMontoPagado);
        JLabel lblCambio = new JLabel("");
        lblCambio.setForeground(Color.BLUE);
        montoPanel.add(lblCambio);
        
        txtMontoPagado.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                try {
                    double pagado = Double.parseDouble(txtMontoPagado.getText());
                    if (pagado >= total) {
                        lblCambio.setText("Cambio: $" + String.format("%.2f", pagado - total));
                        lblCambio.setForeground(new Color(76, 175, 80));
                    } else {
                        lblCambio.setText("Faltan: $" + String.format("%.2f", total - pagado));
                        lblCambio.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
                    lblCambio.setText("");
                }
            }
        });
        mainPanel.add(montoPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnPagar = new JButton("✅ PAGAR");
        JButton btnCancelar = new JButton("❌ Cancelar");
        
        btnPagar.setBackground(new Color(76, 175, 80));
        btnPagar.setForeground(Color.WHITE);
        btnPagar.setFont(new Font("Arial", Font.BOLD, 14));
        
        btnPagar.addActionListener(e -> procesarPago(lblCambio));
        btnCancelar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnPagar);
        buttonPanel.add(btnCancelar);
        mainPanel.add(buttonPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void procesarPago(JLabel lblCambio) {
        String metodo = (String) cbMetodoPago.getSelectedItem();
        double pagado = total;
        
        if (metodo.equals("Efectivo")) {
            try {
                pagado = Double.parseDouble(txtMontoPagado.getText());
                if (pagado < total) {
                    JOptionPane.showMessageDialog(this, "Monto insuficiente. Faltan $" + (total - pagado));
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un monto válido");
                return;
            }
        }
        
        String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        String transaccion = "TRX-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        String comprobante = String.format(
            "╔════════════════════════════════════╗\n" +
            "║         MULTICINE - COMPROBANTE     ║\n" +
            "╠════════════════════════════════════╣\n" +
            "║ Transacción: %-22s ║\n" +
            "║ Fecha: %-26s ║\n" +
            "║ Película: %-23s ║\n" +
            "║ Asientos: %-23s ║\n" +
            "║ Método: %-24s ║\n" +
            "║ Total: $%-25.2f ║\n" +
            "╠════════════════════════════════════╣\n" +
            "║     ¡GRACIAS POR SU COMPRA!         ║\n" +
            "╚════════════════════════════════════╝",
            transaccion, fecha, pelicula, asientos, metodo, total
        );
        
        JOptionPane.showMessageDialog(this, comprobante, "Pago Completado", JOptionPane.INFORMATION_MESSAGE);
        pagoCompletado = true;
        dispose();
    }
    
    public boolean isPagoCompletado() {
        return pagoCompletado;
    }
}