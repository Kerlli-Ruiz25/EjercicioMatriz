/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciomatriz;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class EjercicioMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try ( // 1. Configuración del Scanner y la Matriz
                Scanner sc = new Scanner(System.in)) {
                    int[][] matriz = new int[5][5];
                    
                    System.out.println("--- Llenado de la Matriz 5x5 ---");
                    
                    // 2. Bucles anidados para la lectura de datos
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 5; j++) {
                            System.out.print("Ingrese valor para [" + i + "][" + j + "]: ");
                            // Guardamos el entero en la posición correspondiente
                            matriz[i][j] = sc.nextInt();
                        }
                    }
                    
                    // 3. Impresión de la matriz resultante
                    System.out.println("\n--- Matriz Resultante ---");
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 5; j++) {
                            // Usamos \t para tabular y que las columnas queden alineadas
                            System.out.print(matriz[i][j] + "\t");
                        }
                        // Salto de línea al terminar cada fila
                        System.out.println();
                    }
        }
    }
}
    
