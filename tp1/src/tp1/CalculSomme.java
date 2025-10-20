package tp1;

import java.util.Scanner;

public class CalculSomme {
	public static void main(String[] args) {
		
    Scanner input = new Scanner(System.in);
    
    System.out.print("Entrez le premier nombre : ");
    double nombre1 = input.nextDouble();
    
    System.out.print("Entrez le deuxième nombre : ");
    double nombre2 = input.nextDouble();
    
    double somme = nombre1 + nombre2;
    
    System.out.println("La somme de " + nombre1 + " et " + nombre2 + " est : " + somme);
    input.close();
   }
}
