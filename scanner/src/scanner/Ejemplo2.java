package scanner;
import java.util.Scanner;

public class Ejemplo2 {
	public static void main(String[]args) {
		//Creo Sacnner
		Scanner dato=new Scanner(System.in);
		
		//Declaro variable
		int num;
		
		//Llamo sacnner
		System.out.print("Ingrese un numero: ");
		
		num=dato.nextInt();
		
		//Imprimo resultado
		System.out.print("El numero ingresado es: "+num);
	}

}
