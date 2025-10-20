package ex2;

import java.util.Scanner;

public class nbr {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Veuillez saisir un nombre entier : ");
        if (input.hasNextInt()) {
            int nombre = input.nextInt();
            System.out.println("Nombre saisi : " + nombre);
            
            if (nombre == 0) {
                System.out.println("Zéro est pair");
            } else if (nombre % 2 == 0) {
                System.out.println("Le nombre " + nombre + " est pair");
            } else {
                System.out.println("Le nombre " + nombre + " est impair");
            }
        } else {
            System.out.println("Erreur : Veuillez saisir un nombre entier valide !");
            input.next();
        }
        
        input.close();
    }
}
    
    


