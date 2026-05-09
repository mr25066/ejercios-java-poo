package asociacion;

public class Asociacion {

    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante("AA23001","JUAN","ALARCÓN");
        Estudiante estudiante2 = new Estudiante("LP23001","MARÍA","LÓPEZ");
        
        Curso curso1 = new Curso(1,"INFORMÁTICA BÁSICA",50);
        Curso curso2 = new Curso(2,"ARITMÉTICA BÁSICA",30);
        
        Inscripcion inscripcion1 = new Inscripcion(estudiante1,curso1);
        Inscripcion inscripcion2 = new Inscripcion(estudiante2,curso2); 
        
        inscripcion1.mostrar();
        inscripcion2.mostrar();

    }
}
