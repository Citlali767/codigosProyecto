package controlador;

import javax.swing.JOptionPane;
import modelo.ArchivoTexto;
import modelo.Usuario;
import vista.Login;
import vista.Registro;

public class ControladorUsuario {
    private Registro vistaRegistro;
    private Login vistaLogin;

    
    public ControladorUsuario(Registro vista) {
        this.vistaRegistro = vista;
        this.vistaRegistro.getBtnGuardar().addActionListener(e -> registrar());
    }

    
    public ControladorUsuario(Login vista) {
        this.vistaLogin = vista;
        this.vistaLogin.getBtnIngresar().addActionListener(e -> login());
    }

    private void registrar() {
        try {
            String usuario = vistaRegistro.getTxtUsuario().getText();
            String contraseña = vistaRegistro.getTxtContraseña().getText();

            if (usuario.isEmpty() || contraseña.isEmpty()) {
                JOptionPane.showMessageDialog(vistaRegistro, "Llene todos los campos");
                return;
            }

            Usuario u = new Usuario(usuario, contraseña);

            ArchivoTexto archivo = new ArchivoTexto();
            archivo.abrirArchivoTexto('w', "usuarios.txt");
            archivo.crearLinea(u.toString());
            archivo.cerrarArchivo('w');

            JOptionPane.showMessageDialog(vistaRegistro, "Usuario registrado correctamente");
            
            // Limpiar campos
            vistaRegistro.getTxtUsuario().setText("");
            vistaRegistro.getTxtContraseña().setText("");
            
            // Abrir Login
            vistaRegistro.dispose();
            Login login = new Login();
            new ControladorUsuario(login);
            login.setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vistaRegistro, "Error al registrar: " + e.getMessage());
        }
    }

    private void login() {
        try {
            String usuario = vistaLogin.getTxtUsuario().getText();
            String contraseña = vistaLogin.getTxtContraseña().getText();

            ArchivoTexto archivo = new ArchivoTexto();
            boolean existe = archivo.abrirArchivoTexto('r', "usuarios.txt");

            if (!existe) {
                JOptionPane.showMessageDialog(vistaLogin, "No hay usuarios registrados");
                return;
            }

            Object[][] datos = archivo.obtenerMatrizLineas(2);
            archivo.cerrarArchivo('r');

            boolean valido = false;
            for (Object[] fila : datos) {
                if (fila[0].equals(usuario) && fila[1].equals(contraseña)) {
                    valido = true;
                    break;
                }
            }

            if (valido) {
                JOptionPane.showMessageDialog(vistaLogin, "Bienvenido " + usuario);
            } else {
                JOptionPane.showMessageDialog(vistaLogin, "Usuario o contraseña incorrectos");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vistaLogin, "Error en login: " + e.getMessage());
        }
    }
}