package fr.esgi.poo.java.exam.billettrain.version.deepseek;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : DeepSeek/Deepseek v3
Date : 18/04/2026
Utilisation via : https://deepseek.fr/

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
    private boolean allerRetour;
    private double prix;
    private int numeroPlace;

    // 1. Constructeur naturel
    public BilletTrain(String villeDepart, String villeArrivee, boolean allerRetour, double prix, int numeroPlace) {
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.allerRetour = allerRetour;
        this.prix = prix;
        this.numeroPlace = numeroPlace;
    }

    // 2. Constructeur avec ville départ/arrivée et numéro de siège aléatoire
    public BilletTrain(String villeDepart, String villeArrivee) {
        this(villeDepart, villeArrivee, false, 50.0, genererNumeroPlaceAleatoire());
    }

    // Méthode pour générer un numéro de place aléatoire
    private static int genererNumeroPlaceAleatoire() {
        Random random = new Random();
        int voiture = random.nextInt(9) + 1; // 1-9
        int siege = random.nextInt(100); // 0-99
        return voiture * 100 + siege;
    }

    // 3. Getters pour prix et nature du billet
    public double getPrix() {
        return prix;
    }

    public boolean isAllerRetour() {
        return allerRetour;
    }

    // 4. Méthode pour modifier le numéro de place
    public void modifierPlace(int voiture, int siege) {
        if (voiture < 1 || voiture > 9) {
            throw new IllegalArgumentException("Le numéro de voiture doit être entre 1 et 9");
        }
        if (siege < 0 || siege > 99) {
            throw new IllegalArgumentException("Le numéro de siège doit être entre 0 et 99");
        }
        this.numeroPlace = voiture * 100 + siege;
    }

    // 5. Méthodes pour récupérer voiture et siège séparément
    public int getNumeroVoiture() {
        return numeroPlace / 100;
    }

    public int getNumeroSiege() {
        return numeroPlace % 100;
    }

    // 6. Méthode pour changer le type de billet
    public void changerTypeBillet() {
        this.allerRetour = !this.allerRetour;
        if (this.allerRetour) {
            this.prix *= 2; // AR coûte le double d'un simple
        } else {
            this.prix /= 2; // Simple coûte la moitié d'un AR
        }
    }

    @Override
    public String toString() {
        return "BilletTrain{" +
                "villeDepart='" + villeDepart + '\'' +
                ", villeArrivee='" + villeArrivee + '\'' +
                ", allerRetour=" + allerRetour +
                ", prix=" + prix +
                ", numeroPlace=" + numeroPlace +
                " (Voiture " + getNumeroVoiture() + ", Siège " + getNumeroSiege() + ")" +
                '}';
    }
}