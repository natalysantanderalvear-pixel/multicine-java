package cine.view;

import javax.swing.*;

public class PerfilPanel extends JPanel {

    public PerfilPanel() {

        JTextArea historial = new JTextArea("Historial:\n- Avengers\n- Batman");
        JLabel puntos = new JLabel("Puntos: 100");

        add(historial);
        add(puntos);
    }
}
