package listasconpoopolimorfismo;

public class Refrigerado extends Articulo{

    private int temperatura;

    public Refrigerado(int temperatura, int id, String nombre, double precio) {
        super(id, nombre, precio);
        this.temperatura = temperatura;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
    
    @Override
    public String mostrar(){
        return super.mostrar()+"\nTemperatura: "+this.temperatura+" grados centígrados";
    }


    
}
