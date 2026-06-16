package cine.view;

import javax.swing.*;
import java.awt.*;

public class AsientoPanel extends JPanel {

    public AsientoPanel() {

        setLayout(new GridLayout(5,5));

        for (int i = 0; i < 25; i++) {

            JButton asiento = new JButton("" + (i+1));
            asiento.setBackground(Color.GREEN);

            asiento.addActionListener(e -> {

                if (asiento.getBackground() == Color.GREEN) {
                    asiento.setBackground(Color.YELLOW); 
                } else if (asiento.getBackground() == Color.YELLOW) {
                    asiento.setBackground(Color.RED); 
                }
            });

            add(asiento);
        }
    }
}
