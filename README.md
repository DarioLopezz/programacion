package ejercicio4;

import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		
		 double[] numeros = new double[20];
		 
		 
		 for(int i = 0; i < 20; i++) {
			 
			 System.out.println("Dime un numero");
			 numeros [i] = teclado.nextDouble();
			 
			 
			 
		 }

	}

}
