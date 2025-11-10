package mx.edu.itses.inventory;
public class Product {
    private String NombreProducto;
    private double precio;
    private int existencias;
    private String elemento;
    
    public Product(){
        
    }
    
    public Product(String NombreProducto, double precio, int existencias, String elemento) {
        this.NombreProducto = NombreProducto;
        this.precio = precio;
        this.existencias = existencias;
        this.elemento = elemento;
    }
    public String getNombreProducto() {
        return NombreProducto;
    }

    public void setNombreProducto(String NombreProducto) {
        this.NombreProducto = NombreProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getExistencias() {
        return existencias;
    }

    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

    @Override
    public String toString() {
        return "Producto: " + "NombreProducto=" + NombreProducto + "\n" +
                " precio=" + precio + "\n" +
                " existencias=" + existencias + "\n" +
                " elemento=" + elemento + "\n";
    }
}
