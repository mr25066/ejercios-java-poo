package poo;

import javax.swing.JOptionPane;

public class Persona {
    
    //propiedades
    private String nombre;
    private int edad;
    
    //métodos
    //constructor explícito
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    //constructor implícito
    public Persona() {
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
        JOptionPane.showMessageDialog(null, "Nombre : "+this.nombre+ 
                "\nEdad: "+this.edad);
    }
    
}
