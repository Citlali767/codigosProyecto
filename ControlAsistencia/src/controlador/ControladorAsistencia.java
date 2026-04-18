
package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.Registro;
import vista.Control;

public class ControladorAsistencia {
    private Control vista;

    public ControladorAsistencia(Control vista) {
        this.vista = vista;
        
        this.vista.getBtnGuardar().addActionListener(e -> guardar());
        this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    }
    private void guardar() {
        try {
String nombre = vista.getTxtNombre().getText();
String fecha =vista.getTxtFecha().getText();
String estado = vista.getCboEstado().getSelectedItem().toString();

        Registro R = new Registro(nombre, fecha, estado);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "asistencia.txt");
            archivo.crearLinea(R.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado");
            vista.limpiarCajas();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

 
  private void mostrar() {
    ArchivoTexto archivo = new ArchivoTexto();

    archivo.abrirArchivoTexto('r', "asistencia.txt");

    Object[][] datos = archivo.obtenerMatrizLineas(3);

    archivo.cerrarArchivo('r');

    String[] columnas = {"Nombre", "Fecha", "Estado"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
    
    
}
