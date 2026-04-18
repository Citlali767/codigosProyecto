package controlador;

import modelo.bitacora;
import modelo.ArchivoTexto;
import vista.registro;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class ControladorBitacora {

    private registro vista;

    public ControladorBitacora(registro vista) {
        this.vista = vista;

        this.vista.getBtnGuardar().addActionListener(e -> guardar());
        this.vista.getBtnVer().addActionListener(e -> mostrar());
    }

    private void guardar() {
        try {
            String fecha = vista.getTxtFecha().getText();
String actividad = vista.getTxtActividad().getText();

            bitacora b = new bitacora(fecha, actividad);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "bitacora.txt");
            archivo.crearLinea(b.getFecha() + "," + b.getActividad());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado correctamente");
vista.limpiarCajas();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar");
        }
    }

    private void mostrar() {
        ArchivoTexto archivo = new ArchivoTexto();

        archivo.abrirArchivoTexto('r', "bitacora.txt");

        Object[][] datos = archivo.obtenerMatrizLineas(2);

        archivo.cerrarArchivo('r');

        String[] columnas = {"Fecha", "Actividad"};

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

vista.getTabla().setModel(modelo);   
    }
}