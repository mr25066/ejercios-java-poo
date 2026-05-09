package poo;
public class POO {
    public static void main(String[] args) {
        
        //se han creado objetos, instancias
        Persona persona1 = new Persona("José",50);
        Persona persona2 = new Persona("Lourdes",34);
        Persona invitado = new Persona();
        persona1.mostrar();
        persona2.mostrar();
      ;
        invitado.setEdad(18);
        invitado.mostrar();
        
        
    }    
}
