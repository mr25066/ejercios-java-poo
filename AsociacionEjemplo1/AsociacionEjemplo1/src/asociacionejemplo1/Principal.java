package asociacionejemplo1;

public class Principal {
    
    public static void main(String[] args){
        
        Articulo articulo1 = new Articulo(1,"Pop Corn mediano",3.00);
        Articulo articulo2 = new Articulo(2,"Soda mediana",3.50); 
        Articulo articulo3 = new Articulo(3,"Barra de chocolate grande",4.00);
        Ticket ticket1 = new Ticket(1);
        
        //asociación
        Compra linea1 = new Compra(ticket1,articulo1,2);
        Compra linea2 = new Compra(ticket1,articulo2,2);
        Compra linea3 = new Compra(ticket1,articulo3,1);
        
        linea1.mostrar();
        linea2.mostrar();
        linea3.mostrar();
        
        
    }
    
    
}
