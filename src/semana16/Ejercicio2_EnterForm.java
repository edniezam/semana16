package semana16;

import javax.swing.*;
import java.awt.event.*;

public class Ejercicio2_EnterForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Formulario");
        JTextField campo = new JTextField(15);

        campo.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    JOptionPane.showMessageDialog(null, "Hola " + campo.getText());
                }
            }
        });

        frame.add(campo);
        frame.setSize(300, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
