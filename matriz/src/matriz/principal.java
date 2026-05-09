
package matriz;

import javax.swing.JOptionPane;

public class principal {
    public static void main(String[] args){
        
        do {
           filas=Integer.parseInt(JOptionPane.showInputDialog("INgrese numero de filas"));
        } while (filas<1 || filas>25);
        fmrmatriz form =new fmrmatriz();
        form.setVisible(true);
    }
}
