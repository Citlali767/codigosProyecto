
package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.Calificaciones;
import vista.Sistema;

public class ControladorSistema {
    private Sistema vista;

    public ControladorSistema(Sistema vista) {
        this.vista = vista;
        
        this.vista.getBtnGuardar().addActionListener(e -> guardar());
    this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    
    }
    
   private void guardar() {
        try {
          String nombre = vista.getTxtNombre().getText();
String materia = vista.getTxtMateria().getText();
int calificacion = Integer.parseInt(vista.getTxtCalificacion().getText());

Calificaciones C = new Calificaciones (nombre, materia, calificacion);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "calificaciones.txt");
            archivo.crearLinea(C.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

 
  private void mostrar() {
    ArchivoTexto archivo = new ArchivoTexto();

    archivo.abrirArchivoTexto('r', "calificaciones.txt");

    Object[][] datos = archivo.obtenerMatrizLineas(3);

    archivo.cerrarArchivo('r');

    String[] columnas = {"Nombre", "Materia", "Calificacion"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
    
}
