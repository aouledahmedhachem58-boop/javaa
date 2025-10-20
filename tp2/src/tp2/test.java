package tp2;

import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		 Scanner input = new Scanner(System.in);
			
			System.out.println("donner le rayon r ");
			double r  = input.nextDouble();
		
			   Cercle Cercle1 = new Cercle(r);
		        double surface = Cercle1.calculerSurface();
		        System.out.println("Surface : " + surface);
		        
		      
		 
		        
		        System.out.println("Donner la longueur : ");
		        double longueur = input.nextDouble();
		        
		        System.out.println("Donner la largeur : ");
		        double largeur = input.nextDouble();
		        
		        Rectangle rect = new Rectangle(longueur, largeur);
		        double surface2 = rect.calculerSurface();
		        
		        System.out.println("Surface du rectangle : " + surface2);
		        
		        input.close();
		    }
		


	

}
