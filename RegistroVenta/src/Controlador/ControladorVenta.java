
package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.venta;
import vista.Ventas;


public class ControladorVenta {
    private Ventas vista;

    public ControladorVenta(Ventas vista) {
        this.vista = vista;
   
    this.vista.getBtnGuardar().addActionListener(e -> guardar());
    this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    
    }
     private void guardar() {
        try {
          String fecha = vista.getTxtFecha().getText();
String producto = vista.getTxtProducto().getText();
int cantidad = Integer.parseInt(vista.getTxtCantidad().getText());
int total = Integer.parseInt(vista.getTxtTotal().getText());

venta V = new venta(fecha, producto, cantidad,total);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "ventas.txt");
            archivo.crearLinea(V.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

 
  private void mostrar() {
    ArchivoTexto archivo = new ArchivoTexto();

    archivo.abrirArchivoTexto('r', "ventas.txt");

    Object[][] datos = archivo.obtenerMatrizLineas(4);

    archivo.cerrarArchivo('r');

String[] columnas = {"Fecha", "Producto", "Cantidad", "Total"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
     
}
