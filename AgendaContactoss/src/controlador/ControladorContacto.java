package controlador;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ArchivoTexto;
import modelo.Contactos;
import Agenda.vista.Principal;
import Agenda.vista.ListaContactos;

public class ControladorContacto {
    private Principal vistaPrincipal;

    public ControladorContacto(Principal vista) {
        this.vistaPrincipal = vista;
        this.vistaPrincipal.getBtnAgregar().addActionListener(e -> guardar());
        this.vistaPrincipal.getBtnMostrar().addActionListener(e -> mostrar());
    }

    private void guardar() {
        try {
            String nombre = vistaPrincipal.getTextnombre().getText();
            String telefono = vistaPrincipal.getTextnum().getText();
            String email = vistaPrincipal.getTextemail().getText();

            Contactos c = new Contactos(nombre, telefono, email);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "contactos.txt");
            archivo.crearLinea(c.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(vistaPrincipal, "Guardado");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vistaPrincipal, "Error en datos");
        }
    }

    private void mostrar() {
        ListaContactos lista = new ListaContactos();
        
        ArchivoTexto archivo = new ArchivoTexto();
        archivo.abrirArchivoTexto('r', "contactos.txt");
        Object[][] datos = archivo.obtenerMatrizLineas(3);
        archivo.cerrarArchivo('r');

        String[] columnas = {"Nombre", "Teléfono", "Email"};
        DefaultTableModel modelo = new DefaultTableModel(datos, columnas);
        lista.getTblcontacto().setModel(modelo);  // Nombre correcto del getter
        
        lista.setVisible(true);
    }
}