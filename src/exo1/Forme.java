package exo1;
public abstract class Forme {

    public abstract double calculerSurface();
    public abstract double calculerPerimetre();

    public void afficher() {
        System.out.println("Ceci est une forme géométrique.");
    }
}
