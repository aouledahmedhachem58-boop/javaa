package ex2;

import java.util.Scanner;

public class EX3 { public static void main(String[] args) {
	 Scanner input = new Scanner(System.in);
     
    
     System.out.println("Veuillez saisir une année : ");
     
     if (input.hasNextInt()) {
         int annee = input.nextInt();
         
         boolean estBissextile = false;
         
         if (annee % 400 == 0) {
             estBissextile = true;
         } else if (annee % 100 == 0) {
             estBissextile = false;
         } else if (annee % 4 == 0) {
             estBissextile = true;
         }
         
         if (estBissextile) {
             System.out.println("L'année " + annee + " est bissextile");
         } else {
             System.out.println("L'année " + annee + " n'est pas bissextile");
         }
         
     } else {
         System.out.println("Erreur : Veuillez saisir un nombre entier valide !");
         input.next();
     }
     
     input.close();
 }


