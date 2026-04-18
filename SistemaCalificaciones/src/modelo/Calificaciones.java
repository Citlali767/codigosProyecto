
package modelo;

public class Calificaciones {
    private String nombre;
    private String materia;
    private int calificaciones;

    public Calificaciones(String nombre, String materia, int calificaciones) {
        this.nombre = nombre;
        this.materia = materia;
        this.calificaciones = calificaciones;
    }
    public Calificaciones(){
    this("","",0);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public int getCalificaciones() {
        return calificaciones;
    }

    public void setCalificaciones(int calificaciones) {
        this.calificaciones = calificaciones;
    }

    @Override
    public String toString() {
        return nombre + "," +materia +","+ calificaciones ;
    }

   
    
}
