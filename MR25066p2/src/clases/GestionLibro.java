package clases;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class GestionLibro {

    String ruta = "";
    String rutaUltimo = "";
    String contenido = "", contenidoUltimo;

    public GestionLibro() {
    }

    public void guardar(String isbn, String titulo, String editorial, String fecha, int ejem) {

        String ruta = "src/Archivos/" + isbn;
        String contenido;

        File directorio = new File(ruta);

        // mkdir() crea UN solo directorio
        if (directorio.mkdir()) {
            JOptionPane.showMessageDialog(null, "Directorio creado correctamente.");
            ruta = ruta + "/" + isbn + ".txt";
            contenido = isbn + "\n" + titulo + "\n" + editorial + "\n" + fecha+"\n"+ejem;
            File archivo = new File(ruta);
            if (!archivo.exists()) {
                try {
                    archivo.createNewFile();
                    FileWriter escritura = new FileWriter(archivo);
                    try (BufferedWriter datos = new BufferedWriter(escritura)) {
                        datos.write(contenido);
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Excepción: " + e);
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, ex);
                }
            } else {
                JOptionPane.showMessageDialog(null, "El archivo ya existe");
            }

        } else {
            JOptionPane.showMessageDialog(null, "No se pudo crear el directorio, verifique si ya existe");
        }
    }

 
    public String recuperar(String isbn,int linea) {
         File documento = new File("src/Archivos/" + isbn + "/" + isbn + ".txt");
        this.ruta = "src/Archivos/" + isbn + "/" + isbn + ".txt";
        Scanner obj;
        String salida="";
        int iteracion=1;
        
        File archivo = new File(ruta);
        if (archivo.exists()){
        try {
            obj = new Scanner(documento);
            while (obj.hasNextLine() && iteracion<=linea) {
                salida = obj.nextLine();
                iteracion=iteracion+1;
            }
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null,"Excepción: " + ex);
        }
        }

        return salida;
    }
  
   
}
