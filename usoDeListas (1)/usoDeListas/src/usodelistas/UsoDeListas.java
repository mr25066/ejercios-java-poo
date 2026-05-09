package usodelistas;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
public class UsoDeListas {
    public static void main(String[] args) {
        int posicion;
        String nombre,salida="";
        List<String> estudiantes = new ArrayList<>();
        JTextArea hoja = new JTextArea();
        
        do{
          nombre=JOptionPane.showInputDialog("¿Cuál es su nombre?");
          if (!nombre.equals("")){
            estudiantes.add(nombre);}
        }while(!nombre.equals(""));

        
        for (String estudiante : estudiantes){
            salida=salida+estudiante+"\n";
        }
        hoja.setText(salida);
        JOptionPane.showMessageDialog(null, hoja);
        
    }   
}
