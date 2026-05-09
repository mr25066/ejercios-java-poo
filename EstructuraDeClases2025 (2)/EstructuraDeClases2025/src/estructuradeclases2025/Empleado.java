package estructuradeclases2025;

import javax.swing.JOptionPane;

public class Empleado extends Persona {
    
    protected int id;
    protected double salario;
    protected String jornada;

    public Empleado(int id, double salario, String jornada, String nombre, int edad) {
        super(nombre, edad);
        this.id = id;
        this.salario = salario;
        this.jornada = jornada;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }
    
    @Override
    public void mostrar(){
        JOptionPane.showMessageDialog(null, "Id: "+this.id 
        +"\nNombre: "+this.nombre+"\nEdad: "+this.edad+"\nSalario: $" 
        +this.salario+"\nJornada: "+this.jornada);
    }
    
    
    
}
