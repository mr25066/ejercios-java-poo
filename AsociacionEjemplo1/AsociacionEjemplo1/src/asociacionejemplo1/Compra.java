package asociacionejemplo1;

public class Compra {

    private Ticket correlativo;
    private Articulo id;
    private int cantidad;

    public Compra(Ticket correlativo, Articulo id, int cantidad) {
        this.correlativo = correlativo;
        this.id = id;
        this.cantidad = cantidad;
    }

    public void mostrar(){
        System.out.println("Ha comprado el artículo "+id.getId()
        +" - "+id.getNombre()+" - $"+id.getPrecio()+"\nCantidad: "+this.cantidad 
        +"\nSubtotal: "+(this.cantidad*id.getPrecio()));
    }

    
}
