
package modelo;

public class Registro {
    private String nombre;
    private String fecha;
    private String estado;

    public Registro(String nombre, String fecha, String estado) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.estado = estado;
    }
    
    public Registro (){
    this("","","");
    
    }

    public String getNombre() {
        return nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return nombre + "," + fecha + "," + estado;
    }
    
}
