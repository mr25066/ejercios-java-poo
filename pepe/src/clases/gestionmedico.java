package clases;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class gestionmedico {

    private String ruta, rutaUltimoMedico, contenido, contenidoUltimo;
    //DefaultComboBoxModel<String> modeloMedico = new DefaultComboBoxModel<>();
    ArrayList<String> especialidades = new ArrayList<>();

    public gestionmedico() {
    }

    public int contar() {
        rutaUltimoMedico = "src/guardar/ultimomedico.txt";

        int ultimo = 0;
        File documento = new File("src/guardar/ultimomedico.txt");
        contenidoUltimo = "0";
        
        File archivoUltimo = new File(rutaUltimoMedico);
        if (!archivoUltimo.exists()) {
        try {
            archivoUltimo.createNewFile();
            FileWriter escrituraUltimo = new FileWriter(archivoUltimo);
            try (BufferedWriter datos = new BufferedWriter(escrituraUltimo)) {
                datos.write(contenidoUltimo);
                //JOptionPane.showMessageDialog(null, "Archivo creado con éxito");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Excepción: " + e);
            }
        } catch (IOException ex) {
            Logger.getLogger(gestionmedico.class.getName()).log(Level.SEVERE, null, ex);
        }
        }
        Scanner obj;
        try {
            obj = new Scanner(documento);
            while (obj.hasNextLine()) {
                ultimo = Integer.parseInt(obj.nextLine());
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Excepción: " + ex);
        }
        return ultimo;
    }

    public void guardar(String id, String nombre, String especialidad) {
        ruta = "src/guardar/medicos.txt";
        rutaUltimoMedico = "src/guardar/ultimomedico.txt";

        if (id.equals("1")) {
            contenido = id + "\t" + nombre + "\t" + especialidad;
        } else {
            contenido = "\n" + id + "\t" + nombre + "\t" + especialidad;
        }

        //anexar datos al archivo medicos.txt
        try (FileWriter fw = new FileWriter(ruta, true)) { // true = agregar
            fw.write(contenido);
            fw.close();
            JOptionPane.showMessageDialog(null, "Datos guardados con éxito");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al escribir en el archivo: " + e.getMessage());
        }

        //actualizar la numeración del medico
        contenidoUltimo = String.valueOf(id);
        File archivoUltimo = new File(rutaUltimoMedico);
        try {
            archivoUltimo.createNewFile();
            FileWriter escrituraUltimo = new FileWriter(archivoUltimo);
            try (BufferedWriter datos = new BufferedWriter(escrituraUltimo)) {
                datos.write(contenidoUltimo);
                //JOptionPane.showMessageDialog(null, "Archivo creado con éxito");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Excepción: " + e);
            }
        } catch (IOException ex) {
            Logger.getLogger(gestionmedico.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public DefaultComboBoxModel<String> obtenerModeloMedicos(String especialidad) {

        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        this.ruta = "src/guardar/medicos.txt";
        File documento = new File(ruta);
        Scanner obj;
        String linea = "";

        try {
            obj = new Scanner(documento);
            while (obj.hasNextLine()) {
                linea = obj.nextLine();
                //JOptionPane.showMessageDialog(null, linea);
                if (linea.contains(especialidad)) {
                    linea = linea.replace("\t", " - ");
                    //JOptionPane.showMessageDialog(null, linea);
                    modelo.addElement(linea);
                }
            }
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Excepción: " + ex);
        }

        return modelo;

    }

    public DefaultComboBoxModel<String> obtenerModeloEspecialidades() {

        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        this.ruta = "src/guardar/medicos.txt";
        File documento = new File(ruta);
        Scanner obj;
        String linea = "";
        boolean existe = false;
        int posicion;

        try {
            obj = new Scanner(documento);
            while (obj.hasNextLine()) {
                linea = obj.nextLine();
                String[] partes = linea.split("\t");
                String id = partes[0];
                String nombre = partes[1];
                String especialidad = partes[2];
                existe = false;
                for (posicion = 0; posicion < modelo.getSize(); posicion++) {
                    if (modelo.getElementAt(posicion).equals(especialidad)) {
                        existe = true;
                    }
                }

                if (existe == false) {
                    modelo.addElement(especialidad);
                }

            }
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Excepción: " + ex);
        }

        return modelo;

    }

    public DefaultComboBoxModel<String> obtenerModeloMedicos() {

        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        this.ruta = "src/guardar/medicos.txt";
        File documento = new File(ruta);
        Scanner obj;
        String linea = "";

        try {
            obj = new Scanner(documento);
            modelo.addElement("<Todos los médicos>");
            while (obj.hasNextLine()) {
                linea = obj.nextLine();
                //JOptionPane.showMessageDialog(null, linea);

                linea = linea.replace("\t", " - ");
                //JOptionPane.showMessageDialog(null, linea);
                modelo.addElement(linea);

            }
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Excepción: " + ex);
        }

        return modelo;

    }

}
