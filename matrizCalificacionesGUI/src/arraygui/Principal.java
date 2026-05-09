package arraygui;
import javax.swing.JOptionPane;
public class Principal {
    public static void main(String[] args){
        
        int filas;
        do{
           filas=Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de filas en la matriz (entre 1 y 25)"));
        }while(filas<1 || filas>25);
        frmNotas form1 = new frmNotas(filas);
        form1.setVisible(true);
    }
}
