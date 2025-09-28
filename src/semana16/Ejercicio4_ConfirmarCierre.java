package semana16;

import javax.swing.*;
import java.awt.event.*;

public class Ejercicio4_ConfirmarCierre {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Confirmar salida");

        ventana.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                int opcion = JOptionPane.showConfirmDialog(null, "¿Desea salir?");
                if (opcion == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        ventana.setSize(300, 150);
        ventana.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        ventana.setVisible(true);
    }
}
