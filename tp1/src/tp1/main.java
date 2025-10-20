package tp1;

import java.util.Scanner;

public class main{
	public static void main(String[] args) {
	    int a = 2;
	    System.out.println("valeur de a = " + a);
	    
	    System.out.print("valeur de a = " + a);
	    
	    System.out.println("coucou");
	    
	    int age = 25;
	    System.out.println(age);
	    
	    double poids = 70.5;
	    System.out.println("L'age de la personne est " + age + ", son poids " + poids + " kg");
	    
	    try (Scanner input = new Scanner(System.in)) {
			System.out.println("Veuillez saisir un nombre décimal (d) : ");
			double d = input.nextDouble();
			
			System.out.println("Veuillez saisir un nombre entier (i) : ");
			int i = input.nextInt();
			
			System.out.println("Veuillez saisir un caractère (c) : ");
			char c = input.next().charAt(0);
			
		       System.out.println("d = " + d);
	            System.out.println("i = " + i);
	            System.out.println("c = " + c);
	            
	            System.out.println("Veuillez saisir votre nom : ");
	            String nom = input.next();
	            
	            double z = d + i;
	            
	            System.out.println("Bonjour " + nom + " la somme est z = " + z);
	     
	            System.out.println("Saisir le premier nombre : ");
	            double nombre1 = input.nextDouble();
	            
	            System.out.println("Saisir le deuxième nombre : ");
	            double nombre2 = input.nextDouble();
	            
	            double somme = nombre1 + nombre2;
	            System.out.println("La somme est : " + somme);
	            
	            System.out.println("Saisir trois nombres entiers : ");
	            int entier1 = input.nextInt();
	            int entier2 = input.nextInt();
	            int entier3 = input.nextInt();
	            
	            int somme3 = entier1 + entier2 + entier3;
	            int produit = entier1 * entier2 * entier3;
	            double moyenne = somme3 / 3.0;
	            
	            System.out.println("Somme : " + somme3);
	            System.out.println("Produit : " + produit);
	            System.out.println("Moyenne : " + moyenne);
	            
	            input.close();
	        }
	    }
}
	    
  