package cine.utils;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class GeneradorQR {
    
    // Genera un código QR simulado (texto formateado)
    public static BufferedImage generarQRSimulado(String texto, int ancho, int alto) {
        BufferedImage image = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        
        // Fondo blanco
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, alto);
        
        // Borde negro
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, ancho - 1, alto - 1);
        
        // Simular patrón de QR con cuadros negros
        g.setColor(Color.BLACK);
        
        // Cuadro superior izquierdo (simulación)
        g.fillRect(10, 10, 40, 40);
        g.setColor(Color.WHITE);
        g.fillRect(15, 15, 30, 30);
        g.setColor(Color.BLACK);
        g.fillRect(20, 20, 20, 20);
        
        // Cuadro superior derecho
        g.fillRect(ancho - 50, 10, 40, 40);
        g.setColor(Color.WHITE);
        g.fillRect(ancho - 45, 15, 30, 30);
        g.setColor(Color.BLACK);
        g.fillRect(ancho - 40, 20, 20, 20);
        
        // Cuadro inferior izquierdo
        g.fillRect(10, alto - 50, 40, 40);
        g.setColor(Color.WHITE);
        g.fillRect(15, alto - 45, 30, 30);
        g.setColor(Color.BLACK);
        g.fillRect(20, alto - 40, 20, 20);
        
        // Puntos aleatorios simulando código QR
        for (int i = 0; i < 200; i++) {
            int x = 60 + (int)(Math.random() * (ancho - 120));
            int y = 60 + (int)(Math.random() * (alto - 120));
            if (Math.random() > 0.5) {
                g.fillRect(x, y, 3, 3);
            }
        }
        
        // Texto del código
        g.setFont(new Font("Monospaced", Font.PLAIN, 8));
        String[] lineas = texto.split("\n");
        int y = alto / 2 - (lineas.length * 8) / 2;
        for (String linea : lineas) {
            if (linea.length() > 20) {
                linea = linea.substring(0, 18) + "...";
            }
            g.drawString(linea, ancho / 2 - 60, y);
            y += 12;
        }
        
        g.dispose();
        return image;
    }
    
    // Muestra el QR simulado en un JLabel
    public static void mostrarQR(JLabel label, String texto) {
        try {
            BufferedImage qrImage = generarQRSimulado(texto, 180, 180);
            ImageIcon icon = new ImageIcon(qrImage);
            label.setIcon(icon);
            label.setText("");
        } catch (Exception e) {
            label.setText("📱 QR: " + texto.substring(0, Math.min(30, texto.length())) + "...");
            label.setFont(new Font("Monospaced", Font.PLAIN, 10));
        }
    }
}