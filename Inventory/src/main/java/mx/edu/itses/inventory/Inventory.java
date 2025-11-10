package mx.edu.itses.inventory;
public class Inventory {

    public static void main(String[] args) {
        
        Product p1 = new Product();
        Product p2 = new Product();
        
        Product p3 = new Product("Lapicera", 10.0, 220, "PO3");
        Product p4 = new Product("Goma", 7.0, 110, "PO4");
        Product p5 = new Product("Lapiz", 12.0, 100, "PO5");
        Product p6 = new Product("Corrector", 30.0, 80, "PO6");
        
        
        p1.setNombreProducto("Libreta");
        p1.setPrecio(20.0);
        p1.setExistencias(300);
        p1.setElemento("P01");
        
        p2.setNombreProducto("Resistol");
        p2.setPrecio(14.0);
        p2.setExistencias(50);
        p2.setElemento("P02");
        
        
        System.out.println("Inventario de productos");
        
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);
    }
}
