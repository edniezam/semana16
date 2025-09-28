package semana16;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Ejercicio3_ColorClick {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cambio de color");
        JPanel panel = new JPanel();

        panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                Random r = new Random();
                Color color = new Color(r.nextInt(256), r.nextInt(256), r.nextInt(256));
                panel.setBackground(color);
            }
        });

        frame.add(panel);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
