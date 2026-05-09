package veterinaria2025;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

public class Gestion {

    private String ruta = "C:\\salida\\";
    private String contenido = "";

    public void guardar(int id, String nombre, String especie, int edad, String fechaRegistro, char sexo) {
        this.ruta = this.ruta + String.valueOf(id) + ".txt";
        this.contenido = id + "\n" + nombre + "\n" + especie + "\n" + edad + "\n" + fechaRegistro + "\n" + sexo;
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
                FileWriter escritura = new FileWriter(archivo);
                try (BufferedWriter datos = new BufferedWriter(escritura)) {
                    datos.write(contenido);
                    JOptionPane.showMessageDialog(null, "Archivo creado con éxito");
                } catch (Exception e) {
                    System.out.println("Excepción: " + e);
                }

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }

        } else {
            JOptionPane.showMessageDialog(null, "El archivo ya existe");
        }

    }

}
