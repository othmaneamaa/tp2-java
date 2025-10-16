import exo1.Cercle;
import exo1.Rectangle;
import exo2.Canard;
import exo2.Oiseau;
import exo2.Poisson;

public class App {
    public static void main(String[] args) throws Exception {
        // Exercice 1
        /*Cercle c = new Cercle(5.0);
        c.afficher();

        System.out.println();

        Rectangle r = new Rectangle(4.0, 3.0);
        r.afficher();*/

        // Exercice 2
        Poisson poisson = new Poisson("Poisson rouge");
        Oiseau oiseau = new Oiseau("Aigle");
        Canard canard = new Canard("Canard");


        poisson.afficherNom();
        poisson.nager();

        System.out.println();

        oiseau.afficherNom();
        oiseau.voler();

        System.out.println();

        canard.afficherNom();
        canard.nager();
        canard.voler();
    }
}
