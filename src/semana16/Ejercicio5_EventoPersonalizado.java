package semana16;

import javax.swing.*;
import java.awt.event.*;

class EventoPersonalizado extends java.util.EventObject {
    public EventoPersonalizado(Object fuente) { super(fuente); }
    public String getMensaje() { return "¡Evento personalizado activado!"; }
}

interface Escuchador {
    void alOcurrir(EventoPersonalizado e);
}

class Generador {
    private Escuchador listener;
    public void setListener(Escuchador l) { listener = l; }
    public void disparar() {
        if (listener != null) listener.alOcurrir(new EventoPersonalizado(this));
    }
}

public class Ejercicio5_EventoPersonalizado {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Evento Personalizado");
        JButton btn = new JButton("Disparar evento");
        Generador g = new Generador();

        g.setListener(e -> System.out.println(e.getMensaje()));
        btn.addActionListener(e -> g.disparar());

        frame.add(btn);
        frame.setSize(300, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
