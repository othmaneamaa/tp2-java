package exo1;
public class Rectangle extends Forme {
    private double longueur;
    private double largeur;


    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }


    public double getLongueur() {
        return longueur;
    }

    public double getLargeur() {
        return largeur;
    }


    @Override
    public double calculerSurface() {
        return longueur * largeur;
    }

    @Override
    public double calculerPerimetre() {
        return 2 * (longueur + largeur);
    }


    @Override
    public void afficher() {
        System.out.println("Forme : Rectangle");
        System.out.println("Longueur : " + longueur);
        System.out.println("Largeur : " + largeur);
        System.out.println("Surface : " + String.format("%.2f", calculerSurface()));
        System.out.println("Périmètre : " + String.format("%.2f", calculerPerimetre()));
    }
}

