package asociacion;

import javax.swing.JOptionPane;

public class Inscripcion {
    
    private Estudiante estudiante;
    private Curso curso;

    public Inscripcion(Estudiante estudiante, Curso curso) {
        this.estudiante = estudiante;
        this.curso = curso;
    }
    
    public void mostrar(){
        JOptionPane.showMessageDialog(null, "El estudiante: "+estudiante.getNombre()+" "+estudiante.getApellido()+" ("+estudiante.getCarne()+"), se ha inscrito en el curso "+curso.getNombre()+" ("+curso.getId()+")");      
    }
}
