package ejercio;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Gestion {

    private String ruta;

    public Gestion() {
    }

    public void guardar(String dui, String nombre, String FECHA, String ftxttelefono) {

        String ruta = "src/shit/" + dui;
        String contenido;

        File directorio = new File(ruta);

        // mkdir() crea UN solo directorio
        if (directorio.mkdir()) {
            JOptionPane.showMessageDialog(null, "Directorio creado correctamente.");
            ruta = ruta + "/" + dui + ".txt";
            contenido = dui + "\n" + nombre + "\n"+ FECHA +"\n" + ftxttelefono;
            File archivo = new File(ruta);
            if (!archivo.exists()) {
                try {
                    archivo.createNewFile();
                    FileWriter escritura = new FileWriter(archivo);
                    try (BufferedWriter datos = new BufferedWriter(escritura)) {
                        datos.write(contenido);
                        JOptionPane.showMessageDialog(null, "Archivo creado con éxito");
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

}
