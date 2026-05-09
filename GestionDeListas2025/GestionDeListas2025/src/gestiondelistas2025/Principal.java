package gestiondelistas2025;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Principal {
   
    public static void main(String[] args){
        
        String carnet,nombre,apellido;
        List<Estudiante> listado = new ArrayList<>();
        JTextArea hoja = new JTextArea();
        String salida="";
        int continuar,alumnos=1;
        
        //entradas
        do{
           Estudiante estudiante = new Estudiante();
           carnet=JOptionPane.showInputDialog("Alumno #"+alumnos+"\nIngrese su carné");
           estudiante.setCarnet(carnet);
           nombre=JOptionPane.showInputDialog("Alumno #"+alumnos+"\nIngrese su(s) nombre(s)");
           estudiante.setNombre(nombre);
           apellido=JOptionPane.showInputDialog("Alumno #"+alumnos+"\nIngrese su(s) apellido(s)");
           estudiante.setApellido(apellido);
           listado.add(estudiante);
           alumnos=alumnos+1;
           continuar=Integer.parseInt(JOptionPane.showInputDialog("¿Desea continuar agregando? 1.Si, Cualquier otro número para terminar"));
        }while(continuar==1);
        
        //salidas
        salida="Carné\tNombre(s)\tApellido(s)\n";
        for (Estudiante elemento : listado){
            salida=salida+elemento.getCarnet()+"\t"+elemento.getNombre() 
                    +"\t"+elemento.getApellido()+"\n";
        }
        hoja.setText(salida);
        JOptionPane.showMessageDialog(null, hoja);
        
    }
    
}
