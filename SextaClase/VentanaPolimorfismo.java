package SextaClase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// POLIMORFISMO

abstract class Saludo {
    abstract String mensaje();
}

class SaludoFormal extends Saludo {
    @Override
    String mensaje(){
        return "Muy buenas noches, es un gusto saludarle.";
    }
}

class SaludoInformal extends Saludo {
    @Override
    String mensaje(){
        return "Hola! Que mas?";
    }
}


// Interfaz Grafica

public class VentanaPolimorfismo extends JFrame{

    public VentanaPolimorfismo(){
        setTitle("Polimorfismo");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new FlowLayout());

        JButton formalBtn = new JButton("Saludo Formal");
        JButton informalBtn = new JButton("Saludo Informal");

        formalBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                mostrarSaludo(new SaludoFormal()); // En el boton de saludo formal, instancio un objeto de saludo formal.
            }
        });

        informalBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                mostrarSaludo(new SaludoInformal()); // En el boton de saludo informal, yo instancio un objeto de saludoInformal.
            }
        });

        add(formalBtn);
        add(informalBtn);

        setVisible(true);
    }

    private void mostrarSaludo(Saludo saludo){
        JOptionPane.showMessageDialog(this, saludo.mensaje()); // Aqui ocurre el poliformismo. Vamos a llamar mensaje, de acuerdo al objeto enviado.
    }


    public static void main(String[] args){
        new VentanaPolimorfismo();
    }
}
