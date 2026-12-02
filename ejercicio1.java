package ejercicio_1;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner ejercicio = new Scanner(System.in);
		
		
		System.out.println("Dime tu Nombre");
		String nombre = ejercicio.nextLine();
		
		System.out.println("Dime tus Apellidos");
		String apellidos = ejercicio.nextLine();
		
		System.out.println("Dime tu Fecha de Nacimiento");
		String nacimiento= ejercicio.nextLine();
		
		double salario;
		System.out.println("Dime tu Salario Bruto");
		salario=ejercicio.nextDouble();
		
		byte años;
		System.out.println("Dime cuantos años llevas trabajando en la empresa");
		años=ejercicio.nextByte();
		
		double resultado;
		
		resultado= salario*0.85;
		
		double aumento;
		
		aumento= salario*0.02*años;
		
		double total;
		
		total= salario + aumento;
		
		
		System.out.println("Estimad@ " + nombre  +  apellidos + "su salario bruto es = " +salario+ ", teniendo en cuenta un IRPF del 15% su salario neto es " +resultado +"Debido a sus = " +años+ " años trabajando en la  empresa su salario se incrementará en un 2% por cada año. El aumento es de =" +aumento+" y el salario total es =" +total);
			
		

	}

}
