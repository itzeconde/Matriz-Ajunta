import java.util.Scanner;

public class Matrizadjunta {
    
    // Calcular determinante 
    public static double determinante2x2(double a, double b, double c, double d) {
        return a * d - b * c;
    }
    
    // Calcular adjunta 
    public static double[][] calcularAdjunta(double[][] m) {
        double[][] adjunta = new double[3][3];
        
        // Fila 0
        adjunta[0][0] = determinante2x2(m[1][1], m[1][2], m[2][1], m[2][2]);
        adjunta[0][1] = -determinante2x2(m[1][0], m[1][2], m[2][0], m[2][2]);
        adjunta[0][2] = determinante2x2(m[1][0], m[1][1], m[2][0], m[2][1]);
        
        // Fila 1
        adjunta[1][0] = -determinante2x2(m[0][1], m[0][2], m[2][1], m[2][2]);
        adjunta[1][1] = determinante2x2(m[0][0], m[0][2], m[2][0], m[2][2]);
        adjunta[1][2] = -determinante2x2(m[0][0], m[0][1], m[2][0], m[2][1]);
        
        // Fila 2
        adjunta[2][0] = determinante2x2(m[0][1], m[0][2], m[1][1], m[1][2]);
        adjunta[2][1] = -determinante2x2(m[0][0], m[0][2], m[1][0], m[1][2]);
        adjunta[2][2] = determinante2x2(m[0][0], m[0][1], m[1][0], m[1][1]);
        
        return adjunta;
    }
    
    // Mostrar matriz
    public static void mostrarMatriz(double[][] matriz, String titulo) {
        System.out.println(titulo);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Files archivos = new Files();
        
        // Leer archivo
        System.out.print("Archivo de entrada: ");
        String archivoEntrada = teclado.nextLine();
        double[][] matriz = archivos.leerMatriz(archivoEntrada);
        
        if (matriz == null) {
            System.out.println("Error al leer el archivo");
            teclado.close();
            return;
        }
        
        // Mostrar original y adjunta
        mostrarMatriz(matriz, "Matriz original:");
        double[][] adjunta = calcularAdjunta(matriz);
        mostrarMatriz(adjunta, "Matriz adjunta:");
        
        // Guardar resultado
        System.out.print("Archivo de salida: ");
        String archivoSalida = teclado.nextLine();
        
        String texto = "";
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                texto += adjunta[i][j] + " ";
            }
            texto += "\n";
        }
        
        archivos.guardarTexto(archivoSalida, texto);
        teclado.close();
    }
}