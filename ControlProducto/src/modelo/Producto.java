package modelo;


public class Producto {
    private String id;
    private String nombre;
    private int cantidad;
     private int precio;

    public Producto(String id, String nombre, int cantidad, int precio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    
    public Producto(){
    this ("","", 0, 0);
    }

    public String getID() {
        return id;
    }

    public void setID(String ID) {
        this.id= id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }
    @Override
    public String toString() {
        return id + ","+nombre + "," + cantidad + "," + precio;
    }
    }
   
    

