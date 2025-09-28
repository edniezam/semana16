package semana16;

import javax.swing.*;
import java.awt.event.*;

public class Ejercicio1_Calculadora {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculadora");
        JTextField txt1 = new JTextField(5);
        JTextField txt2 = new JTextField(5);
        JLabel resultado = new JLabel("Resultado:");
        JButton sumar = new JButton("Sumar");

        sumar.addActionListener(e -> {
            int a = Integer.parseInt(txt1.getText());
            int b = Integer.parseInt(txt2.getText());
            resultado.setText("Resultado: " + (a + b));
        });

        JPanel panel = new JPanel();
        panel.add(txt1);
        panel.add(txt2);
        panel.add(sumar);
        panel.add(resultado);

        frame.add(panel);
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
