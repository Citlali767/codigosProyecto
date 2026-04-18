
package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.Estudiante;
import vista.Registro;


public class ControladorEstudiante {
private Registro vista;

    public ControladorEstudiante(Registro vista) {
        this.vista = vista;
        
        this.vista.getBtnGuardar().addActionListener(e -> guardar());
    this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    
    }
private void guardar() {
        try {
String numControl = vista.getTxtNum().getText();
String nombre = vista.getTxtNombre().getText();
String carrera = vista.getCboCarrera().getSelectedItem().toString();
int promedio = Integer.parseInt(vista.getTxtPromedio().getText());




Estudiante E = new Estudiante (numControl, nombre, carrera, promedio );

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "estudiantes.txt");
            archivo.crearLinea(E.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

 
  private void mostrar() {
    ArchivoTexto archivo = new ArchivoTexto();

    archivo.abrirArchivoTexto('r', "estudiantes.txt");

    Object[][] datos = archivo.obtenerMatrizLineas(4);

    archivo.cerrarArchivo('r');

    String[] columnas = {"NUM.Control","Nombre","Carrera","Promedio"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
    
}
