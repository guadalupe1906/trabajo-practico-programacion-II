package com.mycompany.tp1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TP1 extends JFrame implements ActionListener{
    
    //Componentes
    private JPanel panel;
    private JLabel etiquetaNombre;
    private JTextField campoTexto;
    private JButton botonSaludar;
    private JLabel etiquetaResultado;
    
    //constructor
    public TP1 (){
    

        //Ventana principal
        setSize(400, 200);

        //crear panel
        panel = new JPanel ();
        
        //crear componentes
        etiquetaNombre = new JLabel ("Introduce tu nombre");
        
        campoTexto = new JTextField(20);
        
        botonSaludar = new JButton ("Saludar");
        
        etiquetaResultado = new JLabel ("");
        
        //Asociar ActionListener al boton
        botonSaludar.addActionListener(this);
        
        //agregar componentes al panel
        panel.add(etiquetaNombre);
        panel.add(campoTexto);
        panel.add(botonSaludar);
        panel.add(etiquetaResultado);
                       
        add(panel);

        setVisible(true);
}
    
//Evento del boton
    @Override
       public void actionPerformed(ActionEvent e) {
           //Obtener tecte]o del JTextField
           String nombre = campoTexto.getText();
           
           //Mostrar saludo
           etiquetaResultado.setText ("Hola " + nombre);
           
       }


//main
       public static void main(String [] args) {
           new TP1();
       }
}