
package Clases;

public class Producto {
    private String idprocducto,nombre,descripccion,precio, categoria;

    public Producto(String idprocducto, String nombre, String descripccion, String precio,String categoria) {
        this.idprocducto = idprocducto;
        this.nombre= nombre;
        this.descripccion = descripccion;
        this.precio= precio;
        this.categoria=categoria;
        
    }

    public Producto() {
    }

    public String getIdprocducto() {
        return idprocducto;
    }

    public void setIdprocducto(String idprocducto) {
        this.idprocducto = idprocducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripccion() {
        return descripccion;
    }

    public void setDescripccion(String descripccion) {
        this.descripccion = descripccion;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    

    

  
    @Override
    public String toString(){
    return this.idprocducto;
    }
}
