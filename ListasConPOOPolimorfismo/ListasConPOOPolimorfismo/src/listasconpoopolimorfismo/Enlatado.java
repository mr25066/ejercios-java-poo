package listasconpoopolimorfismo;
public class Enlatado extends Articulo{
    
    private int contenido; //gramos

    public Enlatado(int contenido, int id, String nombre, double precio) {
        super(id, nombre, precio);
        this.contenido = contenido;
    }

    public int getContenido() {
        return contenido;
    }

    public void setContenido(int contenido) {
        this.contenido = contenido;
    }
    
    @Override
    public String mostrar(){
        return super.mostrar()+"\nContenido: "+this.contenido+" gramos";
    }
    
}
