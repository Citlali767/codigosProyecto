
package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.Registro;
import vista.registro;

public class ControladorPedido {
    private registro vista;

    public ControladorPedido(registro vista) {
        this.vista = vista;
        
        this.vista.getBtnGuardar().addActionListener(e -> guardar());
    this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    }
private void guardar() {
        try {
          String cliente = vista.getTxtCliente().getText();
String producto = vista.getTxtProducto().getText();
int cantidad = Integer.parseInt(vista.getTxtCantidad().getText());

Registro R = new Registro(cliente, producto, cantidad);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "pedidos.txt");
            archivo.crearLinea(R.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

 
  private void mostrar() {
    ArchivoTexto archivo = new ArchivoTexto();

    archivo.abrirArchivoTexto('r', "pedidos.txt");

    Object[][] datos = archivo.obtenerMatrizLineas(3);

    archivo.cerrarArchivo('r');

    String[] columnas = {"Cliente", "Producto", "Cantidad"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
     
}
