package clases;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Gestorcita {
      private String fecha, ruta;

    public String verCitas(String fecha, String datosMedico) {

        String salida = "", linea = "";
        String fechaTexto = fecha;
        String[] partes = fechaTexto.split("/");

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int anio = Integer.parseInt(partes[2]);

        this.ruta = "src/archivos/" + anio + "/" + mes + "/" + dia + ".txt";

        File documento = new File(ruta);
        Scanner obj;
        File archivo = new File(ruta);

        if (archivo.exists()) {
            if (!datosMedico.equals("<Todos los médicos>")) {
                try {
                    obj = new Scanner(documento);
                    while (obj.hasNextLine()) {
                        linea = obj.nextLine();
                        if (linea.contains(datosMedico)) {
                            linea = linea.replace("\t", " - ");
                            salida = salida + linea + "\n";
                        }
                    }
                } catch (FileNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Excepción: " + ex);
                }
            } else {
                try {
                    obj = new Scanner(documento);
                    while (obj.hasNextLine()) {
                        linea = obj.nextLine();

                        linea = linea.replace("\t", " - ");
                        salida = salida + linea + "\n";

                    }
                } catch (FileNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Excepción: " + ex);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "No existe el archivo del día " + fecha);
        }
        return salida;

    }

    public void crearCita(String fecha, String hora, String datosCliente, String datosMascota, String medico) {
        String fechaTexto = fecha;
        String[] partes = fechaTexto.split("/");

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int anio = Integer.parseInt(partes[2]);

        this.ruta = "src/archivos/" + anio + "/" + mes + "/" + dia + ".txt";

        String contenido;

        File archivo = new File(ruta); //verificar si es primera cita por anotar
        if (archivo.length() == 0) {
            contenido = fecha + "\t" + hora + "\t" + datosCliente + "\t" + datosMascota + "\t" + medico;
        } else {
            contenido = "\n" + fecha + "\t" + hora + "\t" + datosCliente + "\t" + datosMascota + "\t" + medico;
        }

        //anexar datos al archivo medicos.txt
        try (FileWriter fw = new FileWriter(ruta, true)) { // true = agregar
            fw.write(contenido);
            fw.close();
            System.out.println("Datos agregados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
    
}
