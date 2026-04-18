
package controlador;
import modelo.Producto;
import modelo.ArchivoTexto;
import Vista.Inventario;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;


public class ControladorProducto {
    private Inventario vista;

    public ControladorProducto(Inventario vista) {
        this.vista = vista;

        this.vista.getBtnGuardar().addActionListener(e -> guardar());
        this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    }

    private void guardar() {
        try {
           String id = vista.getTxtId().getText();
String nombre = vista.getTxtNombre().getText();
int precio = Integer.parseInt(vista.getTxtPrecio().getText());
int cantidad = Integer.parseInt(vista.getTxtCantidad().getText());

Producto p = new Producto(id, nombre, cantidad,precio);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "ventas.txt");
            archivo.crearLinea(p.toString());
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

    String[] columnas = {"Id","Nombre", "Cantidad", "Precio"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
}



