package veterinaria2025;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class Gestion {

    private String ruta = "src/archivos/";
    private String contenido = "";

    public void guardar(int id, String nombre, String especie, int edad, String fechaRegistro, char sexo) {
        String rutaUltimo = "src/archivos/ultimo.txt";
        this.contenido = id + "\n" + nombre + "\n" + especie + "\n" + edad + "\n" + fechaRegistro + "\n" + sexo;

        File archivoUltimo = new File(rutaUltimo);
        this.ruta = this.ruta + String.valueOf(id) + ".txt";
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
                this.contenido = String.valueOf(id);
                archivoUltimo.createNewFile();
                FileWriter escrituraUltimo = new FileWriter(archivoUltimo);
                try (BufferedWriter datos = new BufferedWriter(escrituraUltimo)) {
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

    }

    public String recuperar(int id, int linea) {
        File documento = new File("src/archivos/" + id + ".txt");
        String salida = "";
        int iteracion=1;
        Scanner obj;

        try {
            obj = new Scanner(documento);
            while ((obj.hasNextLine()) && (iteracion<=linea)) {

                salida = obj.nextLine();
                iteracion=iteracion+1;
            }

        } catch (FileNotFoundException ex) {
            System.out.println("Excepción: " + ex);
        }
        return salida;
    }

    public int calcular() {
        File documento = new File("src/archivos/ultimo.txt");
        String salida = "";
        Scanner obj;
        try {
            obj = new Scanner(documento);
            while (obj.hasNextLine()) {
                salida = obj.nextLine();
            }

        } catch (FileNotFoundException ex) {
            System.out.println("Excepción: " + ex);
        }
        return Integer.parseInt(salida);
    }

}
