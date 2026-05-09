package estructuradeclases2025;

import javax.swing.JOptionPane;

public class Persona {
    
    protected String nombre;
    protected int edad;
    
    //constructor explícito
    public Persona(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    
    //constructor implícito
    public Persona(){}
    
    public String getNombre(){
        return this.nombre;
    }
    
    public int getEdad(){
        return this.edad;
    }
    
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    public void setEdad(int edad){
        this.edad=edad;
    }
    
    public void mostrar(){
        JOptionPane.showMessageDialog(null, "Nombre: "+this.nombre 
        +"\nEdad: "+this.edad);
    }
}
