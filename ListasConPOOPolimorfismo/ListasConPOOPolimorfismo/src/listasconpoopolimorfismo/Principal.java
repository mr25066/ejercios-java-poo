package listasconpoopolimorfismo;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Principal {
    
    public static void main (String[] args){
        ArrayList<Articulo> listado = new ArrayList<>();
        JTextArea hoja = new JTextArea();
        String salida="";
        
        listado.add(new Enlatado(145,1,"Chicharros salados",2.95));
        listado.add(new Empacado(1.5,2,"Maní salado",4.0));
        listado.add(new Refrigerado(4,3,"Queso fresco",3.99));
        listado.add(new bebidas(500,10,"Power",1.50));
        for (Articulo cadaArticulo : listado){
            salida=salida+cadaArticulo.mostrar()+"\n";
        }
        hoja.setText(salida);
        JOptionPane.showMessageDialog(null, hoja);
    
    }
    
    
    
}
