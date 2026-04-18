
package modelo;

public class bitacora {
    private String Fecha;
    private String Actividad;

    public bitacora(String Fecha, String Actividad) {
        this.Fecha = Fecha;
        this.Actividad = Actividad;
    }
    
    public bitacora(){
        this("","");
    }

    public String getFecha() {
        return Fecha;
    }

    public void setFecha(String Fecha) {
        this.Fecha = Fecha;
    }

    public String getActividad() {
        return Actividad;
    }

    public void setActividad(String Actividad) {
        this.Actividad = Actividad;
    }
  
    }

