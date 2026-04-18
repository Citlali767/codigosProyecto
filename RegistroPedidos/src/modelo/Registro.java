
package modelo;

public class Registro {
    private String cliente ;
private String producto;
private int cantidad;

    public Registro(String Cliente, String producto, int cantidad) {
        this.cliente = Cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }
     
    public Registro (){
    this("","",0);
    }

    public String getCliente() {
        return cliente;
    }

   public String getProducto() {  
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return cliente + "," + producto + "," + cantidad;
    }
    
}
