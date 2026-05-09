
package Clases;


public class Categoria {
    private String idCategoriaString,categoriaString;

    public Categoria(String idCategoriaString, String categoriaString) {
        this.idCategoriaString = idCategoriaString;
        this.categoriaString = categoriaString;
    }

    public Categoria() {
    }
    
    

    public String getIdCategoriaString() {
        return idCategoriaString;
    }

    public void setIdCategoriaString(String idCategoriaString) {
        this.idCategoriaString = idCategoriaString;
    }

    public String getCategoriaString() {
        return categoriaString;
    }

    public void setCategoriaString(String categoriaString) {
        this.categoriaString = categoriaString;
    }
    
    @Override
    public String toString(){
        return this.categoriaString;
    }


}
