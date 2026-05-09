package listasconpoopolimorfismo;
public class bebidas extends Articulo {
    int militros;

    public bebidas(int militros, int id, String nombre, double precio) {
        super(id, nombre, precio);
        this.militros = militros;
    }

    public int getMilitros() {
        return militros;
    }

    public void setMilitros(int militros) {
        this.militros = militros;
    }
public String mostrar(){
        return super.mostrar()+"\nMilitros: "+this.militros+" ml";
    }
   
}
