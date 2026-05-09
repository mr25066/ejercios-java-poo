
package jdwpf;

import javax.swing.JOptionPane;

public class principal {
    
    public static void main(String[] args) {
        int filas;
       filas= Integer.parseInt( JOptionPane.showInputDialog(null, "escrube fikas"));
    fjo nuevo= new fjo(filas);
    nuevo.setVisible(true);
    
    }
}
