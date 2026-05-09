package asociacion;
public class Estudiante {
    private String carne;
    private String nombre;
    private String apellido;

    public Estudiante(String carne, String nombre, String apellido) {
        this.carne = carne;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Estudiante() {
    }

    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    
}
