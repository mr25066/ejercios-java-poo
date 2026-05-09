package estructuradeclases2025;
public class Principal {
    public static void main (String[] args){
        
        Persona visitante = new Persona("Juan López",32);
        Estudiante alumno1 = new Estudiante("AA25001","INGENIERÍA DE SISTEMAS INFORMÁTICOS",false,"MARÍA ACOSTA",18);
        Empleado empleado1 = new Empleado(99,1500.00,"Tiempo completo","José Mendez",45);                    
        Docente docente80 = new Docente("Ingeniería",3,80,2000.00,"Tiempo Completo","Lourdes Martínez",36);
        visitante.mostrar();
        alumno1.mostrar();
        empleado1.mostrar();
        docente80.mostrar();
    }
}
