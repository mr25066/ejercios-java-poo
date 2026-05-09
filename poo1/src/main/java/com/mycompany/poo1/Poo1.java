package com.mycompany.poo1;

import javax.swing.JOptionPane;

public class Poo1 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
       persona persona1 = new persona("jose",50);
       persona persona2 = new persona();
      
       persona1.mostrar();
       persona2.setNombre("Lourdes");
       persona2.setEdad(18);
       persona2.mostrar();
       JOptionPane.showMessageDialog(null, "Nombre de la persona 1"+persona1);
       
    }
}
