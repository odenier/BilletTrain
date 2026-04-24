package fr.esgi.poo.java.exam.billettrain.version.mistral;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : Mistral/Mistral (code interpreter) version Nov 2024
Date : 18/04/2026
Utilisation via : https://chat.mistral.ai/chat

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

public class BilletTrain_v2 {
    private String villeDepart;
    private String villeArrivee;
    private boolean estAllerRetour;
    private double prix;
    private int numeroPlace;

    // 1. Constructeur naturel
    public BilletTrain_v2(String villeDepart, String villeArrivee, boolean estAllerRetour, double prix, int numeroPlace) {
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.estAllerRetour = estAllerRetour;
        this.prix = prix;
        this.numeroPlace = numeroPlace;
    }

    // 2. Constructeur avec ville de départ, ville d'arrivée et numéro de siège aléatoire
    public BilletTrain_v2(String villeDepart, String villeArrivee) {
        this(villeDepart, villeArrivee, false, 25.0, genererNumeroPlaceAleatoire());
    }

    // Méthode pour générer un numéro de place aléatoire
    private static int genererNumeroPlaceAleatoire() {
        Random random = new Random();
        int numeroVoiture = random.nextInt(9) + 1; // Voiture de 1 à 9
        int numeroSiege = random.nextInt(100);    // Siège de 0 à 99
        return numeroVoiture * 100 + numeroSiege;
    }

    // 3. Getter pour le prix
    public double getPrix() {
        return prix;
    }

    // 3. Getter pour la nature du billet
    public String getNatureBillet() {
        return estAllerRetour ? "Aller-Retour" : "Aller simple";
    }

    // 4. Méthode pour modifier le numéro de la place
    public void modifierNumeroPlace(int numeroVoiture, int numeroSiege) {
        if (numeroVoiture >= 1 && numeroVoiture <= 9 && numeroSiege >= 0 && numeroSiege <= 99) {
            this.numeroPlace = numeroVoiture * 100 + numeroSiege;
        } else {
            throw new IllegalArgumentException("Numéro de voiture ou de siège invalide.");
        }
    }

    // 5. Méthode pour obtenir le numéro de la voiture
    public int getNumeroVoiture() {
        return numeroPlace / 100;
    }

    // 5. Méthode pour obtenir le numéro du siège
    public int getNumeroSiege() {
        return numeroPlace % 100;
    }

    // 6. Méthode pour transformer un billet Aller-Retour en Aller simple et vice versa
    public void transformerBillet() {
        if (estAllerRetour) {
            prix /= 2; // Un Aller coûte la moitié du prix d'un Aller-Retour
        } else {
            prix *= 2; // Un Aller-Retour coûte le double d'un Aller
        }
        estAllerRetour = !estAllerRetour;
    }

    // Méthode pour afficher les informations du billet
    @Override
    public String toString() {
        return String.format(
                "Billet de train : %s -> %s%n" +
                        "Type : %s%n" +
                        "Prix : %.2f €%n" +
                        "Place : Voiture %d, Siège %d%n",
                villeDepart, villeArrivee, getNatureBillet(), prix, getNumeroVoiture(), getNumeroSiege()
        );
    }

    // Exemple d'utilisation
    public static void main(String[] args) {
        BilletTrain_v2 billet1 = new BilletTrain_v2("Paris", "Lyon", true, 50.0, 234);
        System.out.println(billet1);

        BilletTrain_v2 billet2 = new BilletTrain_v2("Marseille", "Bordeaux");
        System.out.println(billet2);

        billet2.transformerBillet();
        System.out.println("Après transformation :");
        System.out.println(billet2);
    }
}