package fr.esgi.poo.java.exam.billettrain.version.llama;

import java.util.Random;

/*
Utilisation d'une IA pour répondre au sujet ci-dessous (envoyé tel quel dans son prompt)

IA utilisée : Meta/Llama 4 Maverick
Date : 18/04/2026
Utilisation via : https://comparia.beta.gouv.fr/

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
    private boolean isAllerRetour;
    private double prix;
    private int numeroPlace;

    // Constructeur naturel
    public BilletTrain(String villeDepart, String villeArrivee, boolean isAllerRetour, double prix, int numeroPlace) {
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.isAllerRetour = isAllerRetour;
        this.prix = prix;
        this.numeroPlace = numeroPlace;
    }

    // Constructeur avec ville de départ et d'arrivée et numéro de siège choisi au hasard
    public BilletTrain(String villeDepart, String villeArrivee) {
        this(villeDepart, villeArrivee, true, 100.0, genererNumeroPlaceAleatoire());
    }

    // Getter pour le prix
    public double getPrix() {
        return prix;
    }

    // Getter pour la nature du billet
    public String getNatureBillet() {
        return isAllerRetour ? "Aller-Retour" : "Aller simple";
    }

    // Méthode pour modifier le numéro de la place
    public void setNumeroPlace(int numeroVoiture, int numeroSiege) {
        if (numeroVoiture < 1 || numeroVoiture > 9) {
            throw new IllegalArgumentException("Numéro de voiture invalide");
        }
        if (numeroSiege < 0 || numeroSiege > 99) {
            throw new IllegalArgumentException("Numéro de siège invalide");
        }
        this.numeroPlace = numeroVoiture * 100 + numeroSiege;
    }

    // Méthode pour renvoyer le numéro de la voiture
    public int getNumeroVoiture() {
        return numeroPlace / 100;
    }

    // Méthode pour renvoyer le numéro du siège
    public int getNumeroSiege() {
        return numeroPlace % 100;
    }

    // Méthode pour transformer un billet AR en billet simple et vice versa
    public void inverserTypeBillet() {
        isAllerRetour = !isAllerRetour;
        prix = isAllerRetour ? prix * 2 : prix / 2;
    }

    // Méthode privée pour générer un numéro de place aléatoire
    private static int genererNumeroPlaceAleatoire() {
        Random random = new Random();
        int numeroVoiture = random.nextInt(9) + 1;
        int numeroSiege = random.nextInt(100);
        return numeroVoiture * 100 + numeroSiege;
    }

    public static void main(String[] args) {
        BilletTrain billet1 = new BilletTrain("Paris", "Lyon", true, 120.0, 234);
        System.out.println("Billet 1 : " + billet1.getNatureBillet() + " - Prix : " + billet1.getPrix());
        System.out.println("Numéro de place : " + billet1.numeroPlace + " (Voiture : " + billet1.getNumeroVoiture() + ", Siège : " + billet1.getNumeroSiege() + ")");
        billet1.inverserTypeBillet();
        System.out.println("Billet 1 après inversion : " + billet1.getNatureBillet() + " - Prix : " + billet1.getPrix());

        BilletTrain billet2 = new BilletTrain("Marseille", "Toulouse");
        System.out.println("Billet 2 : " + billet2.getNatureBillet() + " - Prix : " + billet2.getPrix());
        System.out.println("Numéro de place : " + billet2.numeroPlace + " (Voiture : " + billet2.getNumeroVoiture() + ", Siège : " + billet2.getNumeroSiege() + ")");
    }
}