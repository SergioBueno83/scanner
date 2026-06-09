package scanner;
import java.util.Scanner;

public class Ejemplo1 {
	public static void main(String[]args) {
		
		//Creo el scanner		
		Scanner dato=new Scanner(System.in);
		
		//Declaro la variable
		String nombre;
		
		//Llamo a sacnner
		System.out.print("Ingresa tu nombre: ");
		nombre=dato.next();
		
		//Imprimo resultado
		System.out.print("Bienvenido "+nombre+" !!!");
		
	}

}
