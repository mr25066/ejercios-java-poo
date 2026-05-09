package arraygui;
import javax.swing.JOptionPane;
public class Principal {
    public static void main(String[] args){
        
        int tamanio;
        do{
           tamanio=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el tamaño del vector (entre 1 y 25)"));
        }while(tamanio<1 || tamanio>25);
        frmNotas form1 = new frmNotas(tamanio);
        form1.setVisible(true);
    }
}
