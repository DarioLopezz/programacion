package ejercicio3;

import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

	        int N, M;
	        int positivos = 0;
	        int negativos = 0;
	        int ceros = 0;

	        System.out.print("Introduce el número de filas: ");
	        N = teclado.nextInt();

	        System.out.print("Introduce el número de columnas: ");
	        M = teclado.nextInt();

	        int[][] matriz = new int[N][M];

	       
	        for (int i = 0; i < N; i++) {
	            for (int j = 0; j < M; j++) {
	                System.out.print("Introduce el valor [" + i + "][" + j + "]: ");
	                matriz[i][j] = teclado.nextInt();
	            }
	        }

	       
	        for (int i = 0; i < N; i++) {
	            for (int j = 0; j < M; j++) {

	                if (matriz[i][j] > 0) {
	                    positivos++;
	                } else if (matriz[i][j] < 0) {
	                    negativos++;
	                } else {
	                    ceros++;
	                }
	            }
	        }

	     
	        System.out.println("Valores positivos: " + positivos);
	        System.out.println("Valores negativos: " + negativos);
	        System.out.println("Valores iguales a cero: " + ceros);

	}

}
