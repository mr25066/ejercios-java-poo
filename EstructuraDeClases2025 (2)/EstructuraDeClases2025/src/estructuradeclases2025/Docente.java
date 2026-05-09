package estructuradeclases2025;

import javax.swing.JOptionPane;

public class Docente extends Empleado {
    
    private String departamento;
    private int cursos;

    public Docente(String departamento, int cursos, int id, double salario, String jornada, String nombre, int edad) {
        super(id, salario, jornada, nombre, edad);
        this.departamento = departamento;
        this.cursos = cursos;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public int getCursos() {
        return cursos;
    }

    public void setCursos(int cursos) {
        this.cursos = cursos;
    }
    
    @Override
    public void mostrar(){
        JOptionPane.showMessageDialog(null, "Id: "+this.id 
        +"\nNombre: "+this.nombre+"\nEdad: "+this.edad+"\nSalario: $" 
        +this.salario+"\nJornada: "+this.jornada 
        +"\nDepartamento: "+this.departamento 
        +"\nCursos que imparte: "+this.cursos);
    }
    
}
