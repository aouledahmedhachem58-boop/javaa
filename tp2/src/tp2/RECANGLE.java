package tp2;

public class RECANGLE {
     double longueur;
    double largeur;
    
    public  Rectangle (double longueur, double largeur) ;{
        this.longueur = longueur;
        this.largeur = largeur;
    }
    
    public double calculerSurface() {
        return longueur * largeur;
    }

}
