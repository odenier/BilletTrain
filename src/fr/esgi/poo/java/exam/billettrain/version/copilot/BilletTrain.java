package fr.esgi.poo.java.exam.billettrain.version.copilot;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : Microsoft/Copilot (smart)
Date : 18/04/2026
Utilisation via : https://copilot.microsoft.com/

----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Coder une classe BilletTrain qui permet de modéliser un billet de train pour une personne unique selon les caractéristiques suivantes : Une ville de départ, une ville d’arrivée, si le billet est un billet Aller simple ou Aller-Retour (booléen), le prix du billet (nombre décimal), le numéro de la place (nombre entier) (défini par 3 chiffres ABB où A est le numéro (1 à 9) de la voiture et BB le numéro du siège (0 à 99)). Par exemple, la place 234 correspond au siège 34 dans la voiture 2. Coder les opérations suivantes :
1. le constructeur naturel
2. un constructeur avec la ville de départ et d’arrivée et le numéro de siège choisi au hasard (bonus: réutilisation du constructeur naturel en choisissant à votre convenance les autres valeurs)
3. un getter pour le prix et un getter pour la nature du billet (Aller simple ou Aller-Retour)
4. une méthode pour modifier le numéro de la place avec 2 paramètres : numéro voiture et numéro siège
5. deux méthodes pour renvoyer distinctement le numéro de la voiture et du siège
6. une seule méthode pour transformer un billet AR en billet simple et vice versa (ne pas oublier de modifier son prix sachant qu’un Aller coûte la moitié du prix d’un AR)

Peux tu me proposer le code Java correspondant ?
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Bilan : OK
 */

public class BilletTrain {

    private String villeDepart;
    private String villeArrivee;
    private boolean allerRetour;   // true = AR, false = Aller simple
    private double prix;
    private int numeroPlace;       // Format ABB : A = voiture (1-9), BB = siège (00-99)

    // 1. Constructeur naturel
    public BilletTrain(String villeDepart, String villeArrivee, boolean allerRetour, double prix, int numeroPlace) {
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.allerRetour = allerRetour;
        this.prix = prix;
        this.numeroPlace = numeroPlace;
    }

    // 2. Constructeur avec villes et numéro de siège aléatoire
    //    Bonus : réutilisation du constructeur naturel
    public BilletTrain(String villeDepart, String villeArrivee) {
        this(villeDepart, villeArrivee, false, 50.0, genererPlaceAleatoire());
    }

    private static int genererPlaceAleatoire() {
        Random r = new Random();
        int voiture = r.nextInt(9) + 1;      // 1 à 9
        int siege = r.nextInt(100);         // 0 à 99
        return voiture * 100 + siege;
    }

    // 3. Getters
    public double getPrix() {
        return prix;
    }

    public boolean isAllerRetour() {
        return allerRetour;
    }

    // 4. Modifier le numéro de la place
    public void modifierPlace(int numeroVoiture, int numeroSiege) {
        if (numeroVoiture < 1 || numeroVoiture > 9 || numeroSiege < 0 || numeroSiege > 99) {
            throw new IllegalArgumentException("Numéro de voiture ou de siège invalide");
        }
        this.numeroPlace = numeroVoiture * 100 + numeroSiege;
    }

    // 5. Méthodes pour renvoyer voiture et siège
    public int getNumeroVoiture() {
        return numeroPlace / 100;
    }

    public int getNumeroSiege() {
        return numeroPlace % 100;
    }

    // 6. Transformer un billet AR en simple et inversement
    public void inverserTypeBillet() {
        if (allerRetour) {
            // AR → Aller simple
            allerRetour = false;
            prix = prix / 2.0;
        } else {
            // Aller simple → AR
            allerRetour = true;
            prix = prix * 2.0;
        }
    }

    @Override
    public String toString() {
        return "BilletTrain{" +
                "Départ='" + villeDepart + '\'' +
                ", Arrivée='" + villeArrivee + '\'' +
                ", Type=" + (allerRetour ? "Aller-Retour" : "Aller simple") +
                ", Prix=" + prix +
                ", Voiture=" + getNumeroVoiture() +
                ", Siège=" + getNumeroSiege() +
                '}';
    }
}
