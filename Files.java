import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Files {

    // Leer matriz 3x3 desde archivo
    public double[][] leerMatriz(String nombreArchivo) {
        double[][] matriz = new double[3][3];
        
        try {
            File archivo = new File("C:\\archivos\\" + nombreArchivo);
            Scanner lector = new Scanner(archivo);
            
            
            for (int fila = 0; fila < 3; fila++) {
                for (int columna = 0; columna < 3; columna++) {
                    matriz[fila][columna] = lector.nextDouble();
                }
            }
            
            lector.close();
            return matriz;
            
        } catch (Exception error) {
            System.out.println("Error al leer: " + error.getMessage());
            return null;
        }
    }

    // Guardar texto en archivo
    public void guardarTexto(String nombreArchivo, String texto) {
        try {
            FileWriter escritor = new FileWriter("C:\\archivos\\" + nombreArchivo);
            escritor.write(texto);
            escritor.close();
        } catch (Exception error) {
            System.out.println("Error al guardar: " + error.getMessage());
        }
    }
}