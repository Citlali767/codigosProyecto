
package modelo;
import java.io.*;
import java.util.ArrayList;


public class ArchivoTexto {

    private FileWriter writer;
    private PrintWriter pw;
    private FileReader reader;
    private BufferedReader br;

    public void abrirArchivoTexto(char modo, String nombreArchivo) {
        try {
            if (modo == 'w') {
                writer = new FileWriter(nombreArchivo, true);
                pw = new PrintWriter(writer);
            } else if (modo == 'r') {
                reader = new FileReader(nombreArchivo);
                br = new BufferedReader(reader);
            }
        } catch (Exception e) {
            System.out.println("Error al abrir archivo");
        }
    }

    public void crearLinea(String linea) {
        pw.println(linea);
    }

    public void cerrarArchivo(char modo) {
        try {
            if (modo == 'w') {
                pw.close();
                writer.close();
            } else if (modo == 'r') {
                br.close();
                reader.close();
            }
        } catch (Exception e) {
            System.out.println("Error al cerrar");
        }
    }

    public Object[][] obtenerMatrizLineas(int columnas) {
        ArrayList<String> lineas = new ArrayList<>();

        try {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (Exception e) {}

        Object[][] datos = new Object[lineas.size()][columnas];

        for (int i = 0; i < lineas.size(); i++) {
            String[] partes = lineas.get(i).split(",");
            for (int j = 0; j < columnas; j++) {
                datos[i][j] = partes[j];
            }
        }

        return datos;
    }
}

