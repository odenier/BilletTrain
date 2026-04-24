package fr.esgi.poo.java.exam.billettrain.version.gemini;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : Google/Gemini 3 (rapide)
Date : 18/04/2026
Utilisation via : https://gemini.google.com/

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
    // Attributs
    private String villeDepart;
    private String villeArrivee;
    private boolean estAllerRetour;
    private double prix;
    private int numeroPlace; // Format ABB

    /**
     * 1. Constructeur naturel
     */
    public BilletTrain(String villeDepart, String villeArrivee, boolean estAllerRetour, double prix, int numeroPlace) {
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.estAllerRetour = estAllerRetour;
        this.prix = prix;
        this.numeroPlace = numeroPlace;
    }

    /**
     * 2. Constructeur avec villes et siège aléatoire
     * Bonus : Réutilisation du constructeur naturel (via this)
     */
    public BilletTrain(String villeDepart, String villeArrivee) {
        // On génère une voiture (1-9) et un siège (0-99)
        // Exemple : Voiture 4, siège 12 -> 412
        this(villeDepart, villeArrivee, false, 50.0, (new Random().nextInt(9) + 1) * 100 + new Random().nextInt(100));
    }

    /**
     * 3. Getters pour le prix et la nature du billet
     */
    public double getPrix() {
        return prix;
    }

    public String getNatureBillet() {
        return estAllerRetour ? "Aller-Retour" : "Aller simple";
    }

    /**
     * 4. Modifier le numéro de la place avec 2 paramètres
     */
    public void setPlace(int numVoiture, int numSiege) {
        if (numVoiture >= 1 && numVoiture <= 9 && numSiege >= 0 && numSiege <= 99) {
            this.numeroPlace = (numVoiture * 100) + numSiege;
        } else {
            System.out.println("Erreur : Numéros de voiture ou de siège invalides.");
        }
    }

    /**
     * 5. Méthodes pour renvoyer distinctement la voiture et le siège
     */
    public int getNumeroVoiture() {
        // Pour 234, 234 / 100 donne 2
        return this.numeroPlace / 100;
    }

    public int getNumeroSiege() {
        // Pour 234, 234 % 100 donne 34
        return this.numeroPlace % 100;
    }

    /**
     * 6. Méthode pour basculer entre Aller Simple et Aller-Retour
     */
    public void basculerTypeBillet() {
        if (this.estAllerRetour) {
            // Devient Aller Simple
            this.estAllerRetour = false;
            this.prix = this.prix / 2.0;
        } else {
            // Devient Aller-Retour
            this.estAllerRetour = true;
            this.prix = this.prix * 2.0;
        }
    }

    // Optionnel : Méthode pour afficher les infos du billet
    @Override
    public String toString() {
        return "Billet [" + villeDepart + " -> " + villeArrivee + "] | " +
                getNatureBillet() + " | Place: " + numeroPlace +
                " (Voiture " + getNumeroVoiture() + ", Siège " + getNumeroSiege() + ") | Prix: " + prix + "€";
    }
}
