package nuevaestructura;

import javax.swing.JOptionPane;

public class persona {
    protected String nombre;
   protected int edad;

   //constructor explicito
    public persona(String nombre, int edad) {
        this.nombre= nombre;
        this.edad = edad;
    }

    //constructor implicito
    public persona() {
    }

    public String getnombre() {
        return nombre;
    }

    public void setnombre(String persona) {
        this.nombre = persona;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public void mostrar(){
    JOptionPane.showMessageDialog(null,"Nombre:"+this.nombre+"/nEdad:"+this.edad);
    }
}
