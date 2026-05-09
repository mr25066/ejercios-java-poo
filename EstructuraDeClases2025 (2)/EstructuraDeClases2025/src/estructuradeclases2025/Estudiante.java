package estructuradeclases2025;

import javax.swing.JOptionPane;

public class Estudiante extends Persona {
    
    private String carnet;
    private String carrera;
    private boolean estado;

    public Estudiante(String carnet, String carrera, boolean estado, String nombre, int edad) {
        super(nombre, edad);
        this.carnet = carnet;
        this.carrera = carrera;
        this.estado = estado;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    public String interpretar(){
        if (this.estado==true){
            return "activo";
        }
        else{
            return "inactivo";
        }
    }
    
    @Override
    public void mostrar(){
        JOptionPane.showMessageDialog(null, "Carné: "+this.carnet 
        +"\nNombre: "+this.nombre+"\nEdad: "+this.edad+"\nCarrera: " 
        +this.carrera+"\nEstado: "+this.interpretar());
    }
    
}
