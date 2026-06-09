package scanner;
import java.util.Scanner;

public class Ejemplo3 {
	
	public static void main(String[]arg) {
		//Creo scanner
		Scanner dato=new Scanner(System.in);
		
		//Declaro variables
		int num_ent;
		double num_dec;
		String nom;
		String nom_masc;
		boolean tiene=true;
		char letra_ap;
		
		
		
		
		//Llamo scanner
		System.out.print("Ingrese su edad: ");
		num_ent=dato.nextInt();
		System.out.print("Ingrese su estatura en decimales: ");
		num_dec=dato.nextDouble();
		System.out.print("Ingrese nombre: ");
		nom=dato.next();
		System.out.print("Ingrese tu apellido: " );
		letra_ap=dato.next().charAt(0);
		
		System.out.println("Hola "+nom+" "+letra_ap+". tu edad es: "+num_ent+" anios");
		System.out.println("Tu estatura es: "+num_dec);

		dato.nextLine();
		
		while(tiene) {
				System.out.print("¿Tienes mascota? (si/no): ");
				String respuesta = dato.nextLine();
			if (respuesta.equalsIgnoreCase("si")) {
			    System.out.print("Qué bueno, ¿cómo se llama? ");
			    nom_masc = dato.nextLine();
			    System.out.println("Qué lindo nombre! "+nom_masc);
			    tiene=false;
			} else if(respuesta.equalsIgnoreCase("no")){
			    System.out.println("Qué aburrido, deberías adoptar una.");
			    tiene=false;
			}
			else {
				System.out.println("No la compliques, ingresa si o no.");
				
			}
		}
	}
}
