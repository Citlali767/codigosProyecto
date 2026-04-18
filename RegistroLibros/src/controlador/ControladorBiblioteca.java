
package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.libros;
import vista.Biblioteca;

public class ControladorBiblioteca {
    private Biblioteca vista;

    public ControladorBiblioteca(Biblioteca vista) {
        this.vista = vista;
        
         this.vista.getBtnGuardar().addActionListener(e -> guardar());
    this.vista.getBtnMostrar().addActionListener(e -> mostrar());
    
    }
    
    private void guardar() {
        try {
          String isbn = vista.getTxtIsbn().getText();
String titulo = vista.getTxtTitulo().getText();
String autor = vista.getTxtAutor().getText();


libros L = new libros(isbn , titulo , autor );

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "libros.txt");
            archivo.crearLinea(L.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(null, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

 
  private void mostrar() {
    ArchivoTexto archivo = new ArchivoTexto();

    archivo.abrirArchivoTexto('r', "libros.txt");

    Object[][] datos = archivo.obtenerMatrizLineas(3);

    archivo.cerrarArchivo('r');

    String[] columnas = {"ISBN","Titulo","Autor"};

    DefaultTableModel modelo = new DefaultTableModel(datos, columnas);

    vista.getTabla().setModel(modelo);
    
}
     
    
    
}
