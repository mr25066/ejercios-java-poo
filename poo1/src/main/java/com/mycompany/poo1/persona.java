
package com.mycompany.poo1;

import javax.swing.JOptionPane;

public class persona {
    private String nombre;
  private int edad;

    public persona() {
    }

  
  
    public persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
  
    public void mostrar(){
        JOptionPane.showMessageDialog(null, "Nombre:"+nombre+"Edad:"+edad);
    }
    
    
}
