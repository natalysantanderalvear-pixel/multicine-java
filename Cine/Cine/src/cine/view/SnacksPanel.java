package cine.view;

import javax.swing.*;
import java.awt.*;

public class SnacksPanel extends JPanel {
    private int total = 0;
    private JLabel resultado;
    
    public SnacksPanel() {
        setLayout(new GridLayout(0, 2, 10, 10));
        
        JButton comboGrande = new JButton("Combo Grande $8");
        JButton comboMediano = new JButton("Combo Mediano $5");
        JButton comboPequeno = new JButton("Combo Pequeño $3");
        JButton palomitas = new JButton("Palomitas $4");
        JButton bebidaGrande = new JButton("Bebida Grande $3");
        JButton bebidaMediana = new JButton("Bebida Mediana $2");
        JButton nachos = new JButton("Nachos $4");
        JButton hotDog = new JButton("Hot Dog $3");
        
        resultado = new JLabel("Total: $0");
        resultado.setFont(new Font("Arial", Font.BOLD, 16));
        resultado.setForeground(new Color(76, 175, 80));
        
        comboGrande.addActionListener(e -> agregar(8));
        comboMediano.addActionListener(e -> agregar(5));
        comboPequeno.addActionListener(e -> agregar(3));
        palomitas.addActionListener(e -> agregar(4));
        bebidaGrande.addActionListener(e -> agregar(3));
        bebidaMediana.addActionListener(e -> agregar(2));
        nachos.addActionListener(e -> agregar(4));
        hotDog.addActionListener(e -> agregar(3));
        
        add(comboGrande);
        add(comboMediano);
        add(comboPequeno);
        add(palomitas);
        add(bebidaGrande);
        add(bebidaMediana);
        add(nachos);
        add(hotDog);
        add(new JLabel(""));
        add(resultado);
        
        JButton btnReset = new JButton("Resetear");
        btnReset.addActionListener(e -> {
            total = 0;
            resultado.setText("Total: $0");
        });
        add(btnReset);
    }
    
    private void agregar(int monto) {
        total += monto;
        resultado.setText("Total: $" + total);
    }
    
    public int getTotal() {
        return total;
    }
}