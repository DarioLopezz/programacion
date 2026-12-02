package ejercicio2;

import java.util.Scanner;

class ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		
		int[][] matriz = new int [10][10];
		
		
		for(int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				matriz[i][j] = (i + 1) * (j + 1);
			}
		}
		
		for(int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				 System.out.print(matriz[i][j] + "\t");
			}
			
		}
			
	}



	}


