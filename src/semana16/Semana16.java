/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana16;

/**
 *
 * @author DELL
 */


import javax.swing.*;

public class Semana16 {

    public static void main(String[] args) {
        String[] opciones = {
            "Ejercicio 1: Calculadora",
            "Ejercicio 2: Formulario Enter",
            "Ejercicio 3: Color con clic",
            "Ejercicio 4: Confirmar cierre",
            "Ejercicio 5: Evento personalizado"
        };

        int eleccion = JOptionPane.showOptionDialog(
            null,
            "Selecciona el ejercicio a ejecutar:",
            "Semana 16 - Eventos",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        switch (eleccion) {
            case 0 -> Ejercicio1_Calculadora.main(null);
            case 1 -> Ejercicio2_EnterForm.main(null);
            case 2 -> Ejercicio3_ColorClick.main(null);
            case 3 -> Ejercicio4_ConfirmarCierre.main(null);
            case 4 -> Ejercicio5_EventoPersonalizado.main(null);
            default -> System.out.println("No se seleccionó ninguna opción.");
        }
    }
}

