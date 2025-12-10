package SextaClase;

import javax.swing.*;
import java.awt.event.*;

public class VentanaSimple extends JFrame{

    public VentanaSimple(){
        setTitle("Mi primera ventana");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton boton = new JButton("Haz clic");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                JOptionPane.showMessageDialog(null, "Hola Mundo!");
            }
        });

        add(boton);
        setVisible(true);
    }
 
    public static void main(String[] args){
        new VentanaSimple();
    }
}
