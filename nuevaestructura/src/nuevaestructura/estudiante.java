package nuevaestructura;

import javax.swing.JOptionPane;

public class estudiante extends persona{
   private String carnet;
   private boolean estado;
   private String carrera;

    public estudiante(String carnet, boolean estado, String carrera, String nombre, int edad) {
        super(nombre, edad);
        this.carnet = carnet;
        this.estado = estado;
        this.carrera = carrera;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    private String covertir(){
        
      return significado ;
    }
    public void mostrar(){
    JOptionPane.showMessageDialog(null, "Carnet;"+this.carnet+"/nNombre:"+this.nombre+"/nEdad:"+this.edad+"/Carrera:"+this.carrera+"/nEstado:"+this.estado);
    }
}
