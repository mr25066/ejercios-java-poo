package listasconpoopolimorfismo;
public class Empacado extends Articulo {
    
    private double peso; //libras

    public Empacado(double peso, int id, String nombre, double precio) {
        super(id, nombre, precio);
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    @Override
    public String mostrar(){
        return super.mostrar()+"\nPeso: "+this.peso+" libra(s)";
    }
    
}
