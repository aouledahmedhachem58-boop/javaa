package ex3;
import java.util.ArrayList;
import java.util.Scanner;
class Employe {
    private String nom;
    private String prenom;
    private int age;
    private double salaire;
    
    public Employe(String nom, String prenom, int age, double salaire) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.salaire = salaire;
    }
    
    public double getSalaire() {
        return salaire;
    }
}

public class GestionEmployes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Employe> employes = new ArrayList<>();
        
        while (true) {
            System.out.println("\n--- Saisie d'un nouvel employé ---");
            
            System.out.print("Nom : ");
            String nom = scanner.nextLine();
            
            System.out.print("Prénom : ");
            String prenom = scanner.nextLine();
            
            System.out.print("Âge : ");
            int age = scanner.nextInt();
            
            System.out.print("Salaire : ");
            double salaire = scanner.nextDouble();
            scanner.nextLine();
            
            Employe employe = new Employe(nom, prenom, age, salaire);
            employes.add(employe);
            
            System.out.print("Voulez-vous ajouter un autre employé ? (oui/non) : ");
            String reponse = scanner.nextLine();
            
            if (!reponse.equalsIgnoreCase("oui")) {
                break;
            }
        }
        
        if (!employes.isEmpty()) {
            double salaireMax = employes.get(0).getSalaire();
            for (Employe emp : employes) {
                if (emp.getSalaire() > salaireMax) {
                    salaireMax = emp.getSalaire();
                }
            }
            System.out.println("\nLe salaire le plus grand est : " + salaireMax);
        } else {
            System.out.println("Aucun employé saisi.");
        }
        
        scanner.close();
    }
}